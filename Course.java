package springboot_rest_mysql_app.demo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cid;

    @NotBlank(message = "Course name is required")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Course price is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Course price must be greater than 0")
    private Double price;
}