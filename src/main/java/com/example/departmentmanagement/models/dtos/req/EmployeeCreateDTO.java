package com.example.departmentmanagement.models.dtos.req;

import com.example.departmentmanagement.utils.annotations.FileExtension;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EmployeeCreateDTO {
    @NotBlank(message = "Không được để trống")
    private String fullName;
    @Email(message = "Sai định dạng email")
    private String email;
    @Pattern(regexp = "(03|05|07|08|09|01[2|6|8|9])+([0-9]{8})\\b",message = "Sai định dạng sđt")
    private String phone;
    @Min(5000000)
    private double salary;
    @NotNull
    private Long departmentId;
    @FileExtension(allowedFileExtensions = {".jpeg",".png",".jpg"}, message = "File ảnh chỉ được định dạng (jpg|jpeg|png)")
    private MultipartFile avatarFile;
}
