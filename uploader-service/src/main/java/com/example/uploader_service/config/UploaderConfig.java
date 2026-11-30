package com.example.uploader_service.config;


import com.cloudinary.Cloudinary;
import com.google.auth.oauth2.ServiceAccountCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Map;

@Configuration
public class UploaderConfig {

    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String apiSecret;

    @Bean//cmd +click on cloudinary.java
    public Cloudinary cloudinary() {
        //this is map config of cloudinary that we are using,this is given in cloudinary class
        Map<String, String> config = Map.of(//this is taken from java introduction part of cloudinary doc
                "cloud_name", cloudName,
                "api_key", apiKey,
                "api_secret", apiSecret
        );
        return new Cloudinary(config);
    }

    @Value("${gcloud.storage-access-key}")
    private String gcloudAccessKey;


    //in google cloud guides they have used new builder method: https://docs.cloud.google.com/storage/docs/storage-classes?hl=en
    @Bean
    public Storage storage() throws IOException {
        //storage options is the abstract class provided by spring.cloud.storage
        return StorageOptions.newBuilder()//method provided by the class cmd+click StorageOptions,will see the method newBuilder() with other abstract class etc. and other methos
                .setCredentials(ServiceAccountCredentials.fromStream(
                        new ByteArrayInputStream(gcloudAccessKey.getBytes())))
                .build()
                .getService();
    }
}
//storage options builder can be seen on this page: https://docs.cloud.google.com/java/docs/reference/google-cloud-storage/latest/com.google.cloud.storage.StorageOptions.Builder
//
