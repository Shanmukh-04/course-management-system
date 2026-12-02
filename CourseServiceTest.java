
package springboot_rest_mysql_app.demo;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private Courserepo repo;

    @InjectMocks
    private CourseService service;

    private Course course;

    @BeforeEach
    void setUp() {
        course = new Course();
        course.setCid(1);
        course.setName("Java");
        course.setPrice(5000.0);
    }

    @Test
    void testUpsert() {

        when(repo.save(course)).thenReturn(course);

        Course result = service.upsert(course);

        assertEquals(1, result.getCid());
        assertEquals("Java", result.getName());
        assertEquals(5000.0, result.getPrice());

        verify(repo).save(course);
    }

    // test By ID
    @Test
    void testGetByIdSuccess() {

    when(repo.findById(1)).thenReturn(Optional.of(course));

    Course result = service.getById(1);

    assertEquals(1, result.getCid());
    assertEquals("Java", result.getName());
    assertEquals(5000.0, result.getPrice());

    verify(repo).findById(1);
    }

    @Test
    void testGetByIdNotFound() {

    when(repo.findById(2)).thenReturn(Optional.empty());

    assertThrows(
        CourseNotFoundException.class,
        () -> service.getById(2)
    );

    verify(repo).findById(2);
    }

    // test update course
    @Test
    void testUpdateCourseSuccess() {

    Course updatedCourse = new Course();
    updatedCourse.setName("Spring Boot");
    updatedCourse.setPrice(8000.0);

    when(repo.findById(1)).thenReturn(Optional.of(course));
    when(repo.save(course)).thenReturn(course);

    Course result = service.updateCourse(1, updatedCourse);

    assertEquals("Spring Boot", result.getName());
    assertEquals(8000.0, result.getPrice());

    verify(repo).findById(1);
    verify(repo).save(course);
    }

    // test upadte course not  found
    @Test
    void testUpdateCourseNotFound() {

    when(repo.findById(2)).thenReturn(Optional.empty());

    Course updatedCourse = new Course();
    updatedCourse.setName("Spring Boot");
    updatedCourse.setPrice(8000.0);

    assertThrows(
        CourseNotFoundException.class,
        () -> service.updateCourse(2, updatedCourse)
    );

    verify(repo).findById(2);
    }
    
    // test delete by id
    @Test
    void testDeleteByIdSuccess() {

    when(repo.existsById(1)).thenReturn(true);

    String result = service.deleteById(1);

    assertEquals("Course deleted successfully", result);

    verify(repo).existsById(1);
    verify(repo).deleteById(1);
    }

    // test delete by id not found
    @Test
    void testDeleteByIdNotFound() {

    when(repo.existsById(2)).thenReturn(false);

    assertThrows(
        CourseNotFoundException.class,
        () -> service.deleteById(2)
    );

    verify(repo).existsById(2);
    }
}
