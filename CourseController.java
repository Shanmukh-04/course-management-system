
package springboot_rest_mysql_app.demo;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/courses")
@Tag(
    name = "Course Management",
    description = "APIs for creating, retrieving, updating and deleting courses"
)
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    
    // CREATE COURSE USING DTO
    
    @PostMapping
    public ResponseEntity<ApiResponse<CourseResponse>> saveCourse(
        @Valid @RequestBody CourseRequest request) {

    CourseResponse savedCourse = courseService.createCourse(request);

    ApiResponse<CourseResponse> response = new ApiResponse<>(
            true,
            "Course created successfully",
            savedCourse
    );

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }


   // GET COURSE BY ID USING DTO
    @GetMapping("/{cid}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourse(
        @PathVariable Integer cid) {

    CourseResponse course = courseService.getCourseResponseById(cid);

    ApiResponse<CourseResponse> response = new ApiResponse<>(
            true,
            "Course retrieved successfully",
            course
    );

    return ResponseEntity.ok(response);
    }   

 // GET ALL COURSES USING DTO
    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getAllCourses() {

    List<CourseResponse> courses = courseService.getAllCourseResponses();

    ApiResponse<List<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses retrieved successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }

    
    // UPDATE COURSE USING DTO
    @PutMapping("/{cid}")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(
        @PathVariable Integer cid,
        @Valid @RequestBody CourseRequest request) {

    CourseResponse updatedCourse =
            courseService.updateCourseWithDto(cid, request);

    ApiResponse<CourseResponse> response = new ApiResponse<>(
            true,
            "Course updated successfully",
            updatedCourse
    );

    return ResponseEntity.ok(response);
    }

    // DELETE COURSE
    @DeleteMapping("/{cid}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Integer cid) {

        courseService.deleteById(cid);

        return ResponseEntity.noContent().build();
    }
    // Mapping for Page
    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getCoursesPage(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    Pageable pageable = PageRequest.of(page, size);

    Page<CourseResponse> courses =
            courseService.getAllCourseResponses(pageable);

    ApiResponse<Page<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses retrieved successfully",
            courses
    );

    return ResponseEntity.ok(response);
}
    // for Sorting
    @GetMapping("/sort")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getSortedCourses(
        @RequestParam(defaultValue = "name") String field,
        @RequestParam(defaultValue = "asc") String direction) {

    List<CourseResponse> courses =
            courseService.getSortedCourseResponses(field, direction);

    ApiResponse<List<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses sorted successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }

    // For searching through name
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> searchCourses(
        @RequestParam String name) {

    List<CourseResponse> courses =
            courseService.searchCourseResponses(name);

    ApiResponse<List<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses searched successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }
    // Above the price
    @GetMapping("/filter/above")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getCoursesAbovePrice(
        @RequestParam Double price) {

    List<CourseResponse> courses =
            courseService.getAbovePriceResponses(price);

    ApiResponse<List<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses above price retrieved successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }

    // Below the Price
    @GetMapping("/filter/below")
    public ResponseEntity<ApiResponse<List<CourseResponse>>> getCoursesBelowPrice(
        @RequestParam Double price) {

    List<CourseResponse> courses =
            courseService.getBelowPriceResponses(price);

    ApiResponse<List<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses below price retrieved successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }

    // combined search,pagination and sorting
    @GetMapping("/search/page")
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> searchCoursesPage(
        @RequestParam String name,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "name") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    Page<CourseResponse> courses =
            courseService.searchCourseResponsesWithPagination(name, pageable);

    ApiResponse<Page<CourseResponse>> response = new ApiResponse<>(
            true,
            "Courses searched successfully",
            courses
    );

    return ResponseEntity.ok(response);
    }
}

