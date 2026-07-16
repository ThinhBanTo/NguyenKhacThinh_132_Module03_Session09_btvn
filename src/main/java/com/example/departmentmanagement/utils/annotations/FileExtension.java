package com.example.departmentmanagement.utils.annotations;

import com.example.departmentmanagement.utils.validators.FileExtensionValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import javax.print.Doc;
import java.lang.annotation.*;

@Documented
@Target(ElementType.FIELD)
@Constraint(validatedBy = {FileExtensionValidator.class})
@Retention(RetentionPolicy.RUNTIME)
public @interface FileExtension {
    String message();
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    String[] allowedFileExtensions();
}
