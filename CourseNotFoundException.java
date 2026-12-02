
package springboot_rest_mysql_app.demo;

public class CourseNotFoundException extends RuntimeException {

    public CourseNotFoundException(Integer cid) {
        super("Course not found with ID: " + cid);
    }
}
