package com.example.controller;

import com.example.pojo.Result;
import com.example.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
public class UploadController {
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception{
        log.info("上传文件{}",file.getOriginalFilename());
        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("文件上传成功，返回url{}",url);
        return Result.success(url);
    }


    /*本地磁盘存储方法
        @PostMapping("/upload")
        public Result upload(String name,Integer age,MultipartFile file) throws IOException{
        log.info("接收参数：{}{}{}",name,age,file);
        //读取原始文件名
        string originalFilename = file.getOriginalFilename();
        //新的文件名
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFileName = UUID.randomUUID() + extension;
        //保存文件
        file.transferTo(new File("D:/upload/" + newFileName));
        return Result.success();
        }
     */
}
