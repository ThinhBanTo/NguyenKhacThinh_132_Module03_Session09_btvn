package com.example.departmentmanagement.utils.validators;

import com.example.departmentmanagement.utils.annotations.FileExtension;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.web.multipart.MultipartFile;

public class FileExtensionValidator implements ConstraintValidator<FileExtension, MultipartFile> {
    String[] allowedFileExtensions;

    @Override
    public void initialize(FileExtension constraintAnnotation) {
        allowedFileExtensions = constraintAnnotation.allowedFileExtensions();
    }

    @Override
    public boolean isValid(MultipartFile value, ConstraintValidatorContext context) {
        if (value.isEmpty()) return false;
        String fileName = value.getOriginalFilename();
        if (fileName == null) return false;
        String fileNameLowerCase = fileName.toLowerCase();
        for (String allowedFileExtension : allowedFileExtensions) {
            if (fileNameLowerCase.endsWith(allowedFileExtension)) return true;
        }
        return false;
    }
}
