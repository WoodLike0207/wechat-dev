package com.lb.controller;

import com.lb.grace.result.GraceJSONResult;
import jakarta.servlet.http.HttpServletRequest;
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

    @PostMapping("uploadFace")
    public GraceJSONResult hello(@RequestParam("file")MultipartFile file,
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
}
