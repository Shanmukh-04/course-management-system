package springboot_rest_mysql_app.demo;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = CourseNameValidator.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface CourseName {

    String message() default
            "Course name must contain only letters and spaces, with at least 3 characters";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}