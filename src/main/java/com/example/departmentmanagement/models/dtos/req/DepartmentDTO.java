package com.example.departmentmanagement.models.dtos.req;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class DepartmentDTO {
    @NotBlank(message = "Không để trống")
    @Length(min = 5, max = 50, message = "Chỉ nằm trong 5-50 ký tự")
    private String name;
    @Length(max = 100,message = "Tối đa 100 ký tự")
    private String description;
}
