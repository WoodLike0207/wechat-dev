package com.lb.test;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.UploadObjectArgs;
import io.minio.errors.*;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/**
 * @Title: MinIOTest
 * @Author Wood
 * @Package com.lb.test
 * @Date 2025/8/26 10:14
 * @description:
 */
public class MinIOTest {
    @Test
    public void testUpload() throws ServerException, InsufficientDataException, ErrorResponseException, IOException, NoSuchAlgorithmException, InvalidKeyException, InvalidResponseException, XmlParserException, InternalException {
        MinioClient minioClient = MinioClient.builder()
                                    .endpoint("http://127.0.0.1:9000")
                                    .credentials("imooc","imooc123456")
                                    .build();

        String bucketName = "localjava";
        boolean isExist = minioClient.bucketExists(
                BucketExistsArgs
                        .builder()
                        .bucket(bucketName)
                        .build()
        );

        if (!isExist){
            minioClient.makeBucket(
                    MakeBucketArgs.builder()
                            .bucket(bucketName)
                            .build()
            );
        }else {
            System.out.println("当前【" + bucketName + "】已经存在！");
        }

        minioClient.uploadObject(
                UploadObjectArgs
                        .builder()
                        .bucket(bucketName)
                        .object("myVideo.mp4")
                        .filename("C:\\Users\\Wood\\Videos\\Thoma.mp4")
                        .build()
        );
    }
}
