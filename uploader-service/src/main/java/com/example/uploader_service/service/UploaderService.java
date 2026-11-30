package com.example.uploader_service.service;


import org.springframework.web.multipart.MultipartFile;

public interface UploaderService {

    String upload(MultipartFile file);

    //multipart file is a object in java, that can be used for any kind of file
    //files are stream of objects using multipart file
}
