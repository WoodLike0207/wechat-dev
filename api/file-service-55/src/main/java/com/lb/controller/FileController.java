package com.lb.controller;

import com.lb.MinIOConfig;
import com.lb.MinIOUtils;
import com.lb.api.feign.UserInfoMicroServiceFeign;
import com.lb.exceptions.GraceException;
import com.lb.grace.result.GraceJSONResult;
import com.lb.grace.result.ResponseStatusEnum;
import com.lb.pojo.vo.UsersVO;
import com.lb.pojo.vo.VideoMsgVO;
import com.lb.utils.JcodecVideoUtil;
import com.lb.utils.JsonUtils;
import com.lb.utils.QrCodeUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;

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
    @Resource
    private UserInfoMicroServiceFeign userInfoMicroServiceFeign;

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

        /**
         * 微服务远程调用更新用户头像到数据库 OpenFeign
         * 如果前端没有保存按钮则可以这么做，如果有保存提交按钮，则在前端可以触发
         * 此处则不需要进行微服务调用，让前端触发保存提交到后台进行保存
         */
        GraceJSONResult jsonResult = userInfoMicroServiceFeign.updateFace(userId, faceUrl);
        Object data = jsonResult.getData();

        String json = JsonUtils.objectToJson(data);
        UsersVO usersVO = JsonUtils.jsonToPojo(json, UsersVO.class);


        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("generatorQrCode")
    public String generatorQrCode(String wechatNumber, String userId) throws Exception {
        HashMap<String,String> map = new HashMap<>();
        map.put("wechatNumber", wechatNumber);
        map.put("userId", userId);

        String json = JsonUtils.objectToJson(map);

        // 生成二维码
        String qrCodePath = QrCodeUtils.generateQRCode(json);

        // 把二维码上传到minio中
        if (StringUtils.isNotBlank(qrCodePath)){
            String uuid = UUID.randomUUID().toString();
            String objectName = "wechatNumber" + "/" + userId + "/" + uuid + ".png";
            String imageQrCodeUrl = MinIOUtils.uploadFile(minIOConfig.getBucketName(), objectName, qrCodePath, true);
            return imageQrCodeUrl;
        }

        return null;
    }

    @PostMapping("uploadFriendCircleBg")
    public GraceJSONResult uploadFriendCircleBg(@RequestParam("file")MultipartFile file,
                                      String userId) throws Exception {
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "friendCircleBg" + "/" + userId + "/" + dealWithoutFilename(filename);

        String imgUrl = MinIOUtils.uploadFile(
                minIOConfig.getBucketName(), filename, file.getInputStream(), true
        );


        GraceJSONResult jsonResult = userInfoMicroServiceFeign.updateFriendCircleBg(userId, imgUrl);
        Object data = jsonResult.getData();

        String json = JsonUtils.objectToJson(data);
        UsersVO usersVO = JsonUtils.jsonToPojo(json, UsersVO.class);


        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("uploadChatBg")
    public GraceJSONResult uploadChatBg(@RequestParam("file")MultipartFile file,
                                                String userId) throws Exception {
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "chatBg" + "/" + userId + "/" + dealWithoutFilename(filename);

        String imgUrl = MinIOUtils.uploadFile(
                minIOConfig.getBucketName(), filename, file.getInputStream(), true
        );


        GraceJSONResult jsonResult = userInfoMicroServiceFeign.updateFriendCircleBg(userId, imgUrl);
        Object data = jsonResult.getData();

        String json = JsonUtils.objectToJson(data);
        UsersVO usersVO = JsonUtils.jsonToPojo(json, UsersVO.class);


        return GraceJSONResult.ok(usersVO);
    }

    @PostMapping("uploadFriendCircleImage")
    public GraceJSONResult uploadFriendCircleImage(@RequestParam("file")MultipartFile file,
                                        String userId) throws Exception {
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "friendCircleImage" + "/" + userId + "/" + dealWithoutFilename(filename);

        String imgUrl = MinIOUtils.uploadFile(
                minIOConfig.getBucketName(), filename, file.getInputStream(), true
        );


        return GraceJSONResult.ok(imgUrl);
    }

    @PostMapping("uploadChatPhoto")
    public GraceJSONResult uploadChatPhoto(@RequestParam("file")MultipartFile file,
                                                   String userId) throws Exception {
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "chat" + "/"
                + userId + "/"
                + "photo" + "/"
                + dealWithoutFilename(filename);

        String imgUrl = MinIOUtils.uploadFile(
                minIOConfig.getBucketName(), filename, file.getInputStream(), true
        );


        return GraceJSONResult.ok(imgUrl);
    }

    @PostMapping("uploadChatVideo")
    public GraceJSONResult uploadChatVideo(@RequestParam("file")MultipartFile file,
                                           String userId) throws Exception {
        if (StringUtils.isBlank(userId)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();
        if (StringUtils.isBlank(filename)){
            return GraceJSONResult.errorCustom(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "chat" + "/"
                + userId + "/"
                + "video" + "/"
                + dealWithoutFilename(filename);

        String videoUrl = MinIOUtils.uploadFile(
                minIOConfig.getBucketName(), filename, file.getInputStream(), true
        );

        String coverName = UUID.randomUUID().toString() + ".jpg";
        String coverPath = JcodecVideoUtil.videoFramesPath
                            + File.separator + "videos"
                            + File.separator + coverName;

        File coverFile = new File(coverPath);
        if (!coverFile.getParentFile().exists()){
            coverFile.getParentFile().mkdirs();
        }

        JcodecVideoUtil.fetchFrame(file,coverFile);

        String coverUrl = MinIOUtils.uploadFile(minIOConfig.getBucketName(),
                coverName,
                new FileInputStream(coverFile),
                true);

        VideoMsgVO videoMsgVO = new VideoMsgVO();
        videoMsgVO.setVideoPath(videoUrl);
        videoMsgVO.setCover(coverUrl);

        return GraceJSONResult.ok(videoMsgVO);
    }

    @PostMapping("uploadChatVoice")
    public GraceJSONResult uploadChatVoice(@RequestParam("file") MultipartFile file,
                                           String userId) throws Exception {
        String voiceUrl = uploadForChatFiles(file, userId, "voice");
        return GraceJSONResult.ok(voiceUrl);
    }

    private String uploadForChatFiles(MultipartFile file,
                                      String userId,
                                      String fileType) throws Exception {

        if (StringUtils.isBlank(userId)) {
            GraceException.display(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        String filename = file.getOriginalFilename();   // 获得文件原始名称
        if (StringUtils.isBlank(filename)) {
            GraceException.display(ResponseStatusEnum.FILE_UPLOAD_FAILD);
        }

        filename = "chat"
                + "/" + userId
                + "/" + fileType
                + "/" + dealWithoutFilename(filename);

        String fileUrl = MinIOUtils.uploadFile(minIOConfig.getBucketName(),
                filename,
                file.getInputStream(),
                true);

        return fileUrl;
    }

    private String dealWithFilename(String filename) {
        String suffixName = filename.substring(filename.lastIndexOf("."));
        String fName = filename.substring(0, filename.lastIndexOf("."));
        String uuid = UUID.randomUUID().toString();
        return fName + "-" + uuid + suffixName;
    }

    private String dealWithoutFilename(String filename) {
        String suffixName = filename.substring(filename.lastIndexOf("."));
        String uuid = UUID.randomUUID().toString();
        return uuid + suffixName;
    }

}

