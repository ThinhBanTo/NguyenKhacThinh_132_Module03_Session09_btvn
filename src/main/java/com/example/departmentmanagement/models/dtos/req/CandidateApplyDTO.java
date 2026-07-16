package com.example.departmentmanagement.models.dtos.req;

import com.example.departmentmanagement.utils.annotations.FileExtension;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CandidateApplyDTO {
    @NotBlank(message = "Không được để trống")
    private String name;
    @Email(message = "Sai định dạng email")
    private String email;
    @FileExtension(allowedFileExtensions = ".pdf",message = "File phải là pdf")
    @NotNull(message = "Không được để trống")
    private MultipartFile cvFile;
}
