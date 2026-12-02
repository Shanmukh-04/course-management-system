
package springboot_rest_mysql_app.demo;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private static final Logger logger =
        LoggerFactory.getLogger(CourseService.class);

    private final Courserepo repo;

    public CourseService(Courserepo repo) {
        this.repo = repo;
    }

    // Save a new course
    public Course upsert(Course course) {
    return repo.save(course);
    }

    // Get course by ID
    public Course getById(Integer cid) {
        return repo.findById(cid)
                .orElseThrow(() -> new CourseNotFoundException(cid));
    }

    public CourseResponse getCourseResponseById(Integer cid) {

    logger.info("Fetching course with ID: {}", cid);

    Course course = repo.findById(cid)
            .orElseThrow(() -> {
                logger.warn("Course not found with ID: {}", cid);
                return new CourseNotFoundException(cid);
            });

    return convertToResponse(course);
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    // Update existing course
    public Course updateCourse(Integer cid, Course course) {
    Course existingCourse = repo.findById(cid)
            .orElseThrow(() -> new CourseNotFoundException(cid));
    existingCourse.setName(course.getName());
    existingCourse.setPrice(course.getPrice());
    return repo.save(existingCourse);
    }

    // Delete course by ID
   public String deleteById(Integer cid) {

    logger.info("Deleting course with ID: {}", cid);

    if (!repo.existsById(cid)) {
        logger.warn("Course not found for deletion: {}", cid);
        throw new CourseNotFoundException(cid);
    }

    repo.deleteById(cid);

    logger.info("Course deleted successfully: {}", cid);

    return "Course deleted successfully";
}
    // page Details
    public Page<Course> getAllCourses(Pageable pageable) {
    return repo.findAll(pageable);
    }

    // Sorting courses
    public List<Course> getCoursesSorted(String field, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(field).descending()
            : Sort.by(field).ascending();

    return repo.findAll(sort);
    }
    
    // Search courses by name
    public List<Course> searchCourses(String name) {
    return repo.findByNameContainingIgnoreCase(name);
    }

    // Get courses with price greater than the given amount
    public List<Course> getCoursesAbovePrice(Double price) {
    return repo.findByPriceGreaterThan(price);
    }

    // Get courses with price less than the given amount
    public List<Course> getCoursesBelowPrice(Double price) {
    return repo.findByPriceLessThan(price);
    }

    // Convert CourseRequest DTO into Course Entity
    private Course convertToEntity(CourseRequest request) {

    Course course = new Course();

    course.setName(request.getName());
    course.setPrice(request.getPrice());

    return course;
    }

// Convert Course Entity into CourseResponse DTO
    private CourseResponse convertToResponse(Course course) {

    CourseResponse response = new CourseResponse();

    response.setCid(course.getCid());
    response.setName(course.getName());
    response.setPrice(course.getPrice());

    return response;
    }

    //
    public CourseResponse createCourse(CourseRequest request) {

    logger.info("Creating a new course: {}", request.getName());

    Course course = convertToEntity(request);

    Course savedCourse = repo.save(course);

    logger.info("Course created successfully with ID: {}",
            savedCourse.getCid());

    return convertToResponse(savedCourse);
    }

    public List<CourseResponse> getAllCourseResponses() {

    List<Course> courses = repo.findAll();

    List<CourseResponse> responses = new ArrayList<>();

    for (Course course : courses) {
        CourseResponse response = convertToResponse(course);
        responses.add(response);
    }

    return responses;
    }

    // Update using DTO
    public CourseResponse updateCourseWithDto(
        Integer cid, CourseRequest request) {

    logger.info("Updating course with ID: {}", cid);

    Course course = repo.findById(cid)
            .orElseThrow(() -> {
                logger.warn("Course not found for update: {}", cid);
                return new CourseNotFoundException(cid);
            });

    course.setName(request.getName());
    course.setPrice(request.getPrice());

    Course updatedCourse = repo.save(course);

    logger.info("Course updated successfully: {}", cid);

    return convertToResponse(updatedCourse);
}

    // Pagination 
    public Page<CourseResponse> getAllCourseResponses(Pageable pageable) {

    Page<Course> courses = repo.findAll(pageable);

    return courses.map(this::convertToResponse);
    }

    // Sorting
    public List<CourseResponse> getSortedCourseResponses(
        String field, String direction) {

    List<Course> courses = getCoursesSorted(field, direction);

    List<CourseResponse> responses = new ArrayList<>();

    for (Course course : courses) {
        responses.add(convertToResponse(course));
    }

    return responses;
    }

    // search By name
    public List<CourseResponse> searchCourseResponses(String name) {

    List<Course> courses = searchCourses(name);

    List<CourseResponse> responses = new ArrayList<>();

    for (Course course : courses) {
        responses.add(convertToResponse(course));
    }

    return responses;
    }

    // Filtering By Price
    public List<CourseResponse> getAbovePriceResponses(Double price) {

    List<Course> courses = getCoursesAbovePrice(price);

    List<CourseResponse> responses = new ArrayList<>();

    for (Course course : courses) {
        responses.add(convertToResponse(course));
    }

    return responses;
    }

    public List<CourseResponse> getBelowPriceResponses(Double price) {

    List<Course> courses = getCoursesBelowPrice(price);

    List<CourseResponse> responses = new ArrayList<>();

    for (Course course : courses) {
        responses.add(convertToResponse(course));
    }

    return responses;
    }

    // Combined search and Pagination
    public Page<Course> searchCoursesWithPagination(
        String name, Pageable pageable) {

    return repo.findByNameContainingIgnoreCase(name, pageable);
}
    // Combined Search, Pagination and DTO Conversion
    public Page<CourseResponse> searchCourseResponsesWithPagination(
        String name, Pageable pageable) {

    Page<Course> courses =
            searchCoursesWithPagination(name, pageable);

    return courses.map(this::convertToResponse);
    }
}
