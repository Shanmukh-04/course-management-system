package springboot_rest_mysql_app.demo;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseRequest {

    @CourseName
    private String name;

    @NotNull(message = "Course price is required")
    @DecimalMin(
            value = "0.0",
            inclusive = false,
            message = "Course price must be greater than 0"
    )
    private Double price;
}