package com.lb.controller;

import com.lb.MinIOConfig;
import com.lb.MinIOUtils;
import com.lb.exceptions.GraceException;
import com.lb.grace.result.GraceJSONResult;
import com.lb.grace.result.ResponseStatusEnum;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

/**
 * @Title: FileController
 * @Author Wood
 * @Package com.lb.controller
 * @Date 2025/8/26 8:03
 * @description:
 */
@RestController
@RequestMapping("file")
public class FileController {

    @PostMapping("uploadFace1")
    public GraceJSONResult uploadFace1(@RequestParam("file")MultipartFile file,
                                 String userId,
                                 HttpServletRequest request) throws IOException {
        String filename = file.getOriginalFilename();
        String suffixName = filename.substring(filename.lastIndexOf("."));
        String newFileName = userId + suffixName;

        String rootPath = "D:\\" + File.separator;

        String filePath = rootPath + File.separator + "face" + File.separator + newFileName;

        File newFile = new File(filePath);
        if (!newFile.getParentFile().exists()){
            newFile.getParentFile().mkdirs();
        }

        file.transferTo(newFile);

        return GraceJSONResult.ok();
    }

    @Resource
    private MinIOConfig minIOConfig;

    @PostMapping("uploadFace")
    public GraceJSONResult uploadFace(@RequestParam("file")MultipartFile file,
                                      String userId,
                                      HttpServletRequest request) throws Exception {
       if (StringUtils.isBlank(userId)){
           return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
       }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "face" + "/" + userId + "/" + filename;

        MinIOUtils.uploadFile(minIOConfig.getBucketName(),filename,file.getInputStream());

        String faceUrl = minIOConfig.getFileHost()
                            + "/"
                            + minIOConfig.getBucketName()
                            + "/"
                            + filename;

        return GraceJSONResult.ok(faceUrl);
    }
}

