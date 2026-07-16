package com.example.departmentmanagement.models.services.uploads;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UploadService {
    private final String URL_DIR = System.getProperty("user.dir")+"/uploads/";
    private final Cloudinary cloudinary;

    public String uploadFileToServer(MultipartFile file) {
        try {
            String uuidFileName = UUID.randomUUID().toString() + "." + file.getOriginalFilename();
            Path path = Paths.get(URL_DIR + File.separator + uuidFileName);
            Files.createDirectories(path.getParent());
            file.transferTo(path.toFile());
            return uuidFileName;
        }
        catch (IOException e){
            throw new RuntimeException(e.getMessage());
        }
    }
    public String uploadFileToCloudinary(MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();

            if(originalFilename != null && originalFilename.contains(".")) {
                originalFilename = originalFilename.substring(0,originalFilename.lastIndexOf("."));
            }

            Map uploadParams = ObjectUtils.asMap(
                    "public_id",originalFilename
            );

            Map uploadResult = cloudinary.uploader().upload(file.getBytes(),uploadParams);
            return uploadResult.get("url").toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
