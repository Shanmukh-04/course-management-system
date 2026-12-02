package springboot_rest_mysql_app.demo;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CourseNameValidator
        implements ConstraintValidator<CourseName, String> {

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context) {

        if (value == null || value.trim().length() < 3) {
            return false;
        }

        return value.matches("[a-zA-Z ]+");
    }
}