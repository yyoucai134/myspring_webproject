package com.nwu.controller;

import com.nwu.pojo.Result;
import com.nwu.utils.AliOSSUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Slf4j
@RestController
public class UploadController {
    @Autowired
    private AliOSSUtils aliOSSUtils;
    //文件上传
    /*
    @PostMapping("/upload")
    public Result upload(String username, Integer age,
                         @RequestParam("image") MultipartFile image){
        log.info("文件已上传");
        return Result.success();
    }
     */

    @PostMapping("/upload")
    public Result upload(MultipartFile image) throws IOException {
        log.info("文件上传，文件名：{}",image.getOriginalFilename());

        //调用阿里云OSS工具类进行文件上传
        String url=aliOSSUtils.upload(image);
        log.info("文件上传已完成，其url为：{}",url);
        return Result.success(url);
    }
}
