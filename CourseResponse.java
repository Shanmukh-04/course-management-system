package springboot_rest_mysql_app.demo;

import lombok.Data;

@Data
public class CourseResponse {

    private Integer cid;
    private String name;
    private Double price;
}