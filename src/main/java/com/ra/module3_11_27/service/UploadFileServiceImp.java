package com.ra.module3_11_27.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
@Service
public class UploadFileServiceImp implements UploadFileService {
    @Autowired
    private Cloudinary cloudinary;
    @Override
    public String uploadFile(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        if(originalFilename == null){
            return null;
        }
        if(originalFilename.contains(".")){
            originalFilename = originalFilename.substring(0,originalFilename.lastIndexOf("."));
        }
        Map cloudinaryParam= ObjectUtils.asMap("public_id",originalFilename);
        Map resultMap =null;
        try {
            resultMap=cloudinary.uploader().upload(file.getBytes(),cloudinaryParam);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
        return resultMap.get("url").toString();
    }
}
