
package springboot_rest_mysql_app.demo;

import java.util.List;

import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(CourseController.class)
class CourseControllerTest {

        @Autowired
        private MockMvc mockMvc;

        @Autowired
        private ObjectMapper objectMapper;

        @MockitoBean
        private CourseService courseService;

        // 1. GET ALL COURSES

        @Test
        void testGetAllCourses() throws Exception {

                CourseResponse course = new CourseResponse();
                course.setCid(1);
                course.setName("Java");
                course.setPrice(5000.0);

                when(courseService.getAllCourseResponses())
                                .thenReturn(List.of(course));

                mockMvc.perform(get("/courses"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data[0].cid").value(1))
                                .andExpect(jsonPath("$.data[0].name").value("Java"))
                                .andExpect(jsonPath("$.data[0].price").value(5000.0));
        }

        // 2. POST - CREATE COURSE

        @Test
        void testCreateCourse() throws Exception {

                CourseRequest request = new CourseRequest();
                request.setName("Spring Boot");
                request.setPrice(6000.0);

                CourseResponse response = new CourseResponse();
                response.setCid(2);
                response.setName("Spring Boot");
                response.setPrice(6000.0);

                when(courseService.createCourse(any(CourseRequest.class)))
                                .thenReturn(response);

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))

                                .andExpect(status().isCreated())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.message")
                                                .value("Course created successfully"))
                                .andExpect(jsonPath("$.data.cid").value(2))
                                .andExpect(jsonPath("$.data.name").value("Spring Boot"))
                                .andExpect(jsonPath("$.data.price").value(6000.0));
        }

        // 3. PUT - UPDATE COURSE

        @Test
        void testUpdateCourse() throws Exception {

                CourseRequest request = new CourseRequest();
                request.setName("Advanced Java");
                request.setPrice(8000.0);

                CourseResponse response = new CourseResponse();
                response.setCid(1);
                response.setName("Advanced Java");
                response.setPrice(8000.0);

                when(courseService.updateCourseWithDto(
                                eq(1), any(CourseRequest.class)))
                                .thenReturn(response);

                mockMvc.perform(put("/courses/1")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request)))

                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.message")
                                                .value("Course updated successfully"))
                                .andExpect(jsonPath("$.data.cid").value(1))
                                .andExpect(jsonPath("$.data.name").value("Advanced Java"))
                                .andExpect(jsonPath("$.data.price").value(8000.0));
        }

        // 4. DELETE - DELETE COURSE

        @Test
        void testDeleteCourse() throws Exception {

                mockMvc.perform(delete("/courses/1"))
                                .andExpect(status().isNoContent());

                verify(courseService).deleteById(1);
        }

        // 5. GET COURSE BY ID

        @Test
        void testGetCourseById() throws Exception {

                CourseResponse response = new CourseResponse();
                response.setCid(1);
                response.setName("Python");
                response.setPrice(4000.0);

                when(courseService.getCourseResponseById(1))
                                .thenReturn(response);

                mockMvc.perform(get("/courses/1"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.message")
                                                .value("Course retrieved successfully"))
                                .andExpect(jsonPath("$.data.cid").value(1))
                                .andExpect(jsonPath("$.data.name").value("Python"))
                                .andExpect(jsonPath("$.data.price").value(4000.0));
        }

        // 6. NEGATIVE TEST - EMPTY COURSE NAME

        @Test
        void testEmptyCourseName() throws Exception {

                String json = """
                                {
                                    "name": "",
                                    "price": 5000
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.success").value(false))
                                .andExpect(jsonPath("$.data.name")
                                                .value("Course name must contain only letters and spaces, with at least 3 characters"));
        }

        // 7. NEGATIVE TEST - NULL COURSE NAME

        @Test
        void testNullCourseName() throws Exception {

                String json = """
                                {
                                    "name": null,
                                    "price": 5000
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.name").exists());
        }

        // 8. NEGATIVE TEST - SHORT COURSE NAME

        @Test
        void testShortCourseName() throws Exception {

                String json = """
                                {
                                    "name": "AI",
                                    "price": 5000
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.name").exists());
        }

        // 9. NEGATIVE TEST - NUMBERS IN COURSE NAME

        @Test
        void testCourseNameWithNumbers() throws Exception {

                String json = """
                                {
                                    "name": "Java123",
                                    "price": 5000
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.name").exists());
        }

        // 10. NEGATIVE TEST - SPECIAL CHARACTERS

        @Test
        void testCourseNameWithSpecialCharacters() throws Exception {

                String json = """
                                {
                                    "name": "Java@",
                                    "price": 5000
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.name").exists());
        }

        // 11. NEGATIVE TEST - NULL COURSE PRICE

        @Test
        void testNullCoursePrice() throws Exception {

                String json = """
                                {
                                    "name": "Java",
                                    "price": null
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.price")
                                                .value("Course price is required"));
        }

        // 12. NEGATIVE TEST - ZERO COURSE PRICE

        @Test
        void testZeroCoursePrice() throws Exception {

                String json = """
                                {
                                    "name": "Java",
                                    "price": 0
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.price")
                                                .value("Course price must be greater than 0"));
        }

        // 13. NEGATIVE TEST - NEGATIVE COURSE PRICE

        @Test
        void testNegativeCoursePrice() throws Exception {

                String json = """
                                {
                                    "name": "Java",
                                    "price": -500
                                }
                                """;

                mockMvc.perform(post("/courses")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isBadRequest())
                                .andExpect(jsonPath("$.data.price")
                                                .value("Course price must be greater than 0"));
        }

        // 14. EXCEPTION TEST - COURSE NOT FOUND (GET)

        @Test
        void testGetCourseNotFound() throws Exception {

                when(courseService.getCourseResponseById(99))
                                .thenThrow(new CourseNotFoundException(99));

                mockMvc.perform(get("/courses/99"))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.success").value(false))
                                .andExpect(jsonPath("$.message")
                                                .value("Course not found with ID: 99"))
                                .andExpect(jsonPath("$.data").doesNotExist());
        }

        // 15. EXCEPTION TEST - COURSE NOT FOUND (UPDATE)

        @Test
        void testUpdateCourseNotFound() throws Exception {

                String json = """
                                {
                                    "name": "Java",
                                    "price": 5000
                                }
                                """;

                when(courseService.updateCourseWithDto(
                                eq(99), any(CourseRequest.class)))
                                .thenThrow(new CourseNotFoundException(99));

                mockMvc.perform(put("/courses/99")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(json))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.success").value(false))
                                .andExpect(jsonPath("$.message")
                                                .value("Course not found with ID: 99"));
        }

        // 16. EXCEPTION TEST - COURSE NOT FOUND (DELETE)

        @Test
        void testDeleteCourseNotFound() throws Exception {

                when(courseService.deleteById(99))
                                .thenThrow(new CourseNotFoundException(99));

                mockMvc.perform(delete("/courses/99"))
                                .andExpect(status().isNotFound())
                                .andExpect(jsonPath("$.success").value(false))
                                .andExpect(jsonPath("$.message")
                                                .value("Course not found with ID: 99"));
        }

        // 17. PAGINATION TEST

        @Test
        void testGetCoursesPagination() throws Exception {

                CourseResponse course1 = new CourseResponse();
                course1.setCid(1);
                course1.setName("Java");
                course1.setPrice(5000.0);

                CourseResponse course2 = new CourseResponse();
                course2.setCid(2);
                course2.setName("Python");
                course2.setPrice(4000.0);

                Page<CourseResponse> page = new PageImpl<>(
                                List.of(course1, course2),
                                PageRequest.of(0, 5),
                                2);

                when(courseService.getAllCourseResponses(any()))
                                .thenReturn(page);

                mockMvc.perform(get("/courses/page")
                                .param("page", "0")
                                .param("size", "5"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data.content.length()").value(2))
                                .andExpect(jsonPath("$.data.content[0].name").value("Java"))
                                .andExpect(jsonPath("$.data.content[1].name").value("Python"));
        }

        // 18. SORTING TEST

        @Test
        void testGetSortedCourses() throws Exception {

                CourseResponse course1 = new CourseResponse();
                course1.setCid(1);
                course1.setName("Java");
                course1.setPrice(5000.0);

                CourseResponse course2 = new CourseResponse();
                course2.setCid(2);
                course2.setName("Python");
                course2.setPrice(4000.0);

                when(courseService.getSortedCourseResponses("name", "asc"))
                                .thenReturn(List.of(course1, course2));

                mockMvc.perform(get("/courses/sort")
                                .param("field", "name")
                                .param("direction", "asc"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data[0].name").value("Java"))
                                .andExpect(jsonPath("$.data[1].name").value("Python"));
        }

        // 19. SEARCHING TEST

        @Test
        void testSearchCourses() throws Exception {

                CourseResponse course = new CourseResponse();
                course.setCid(1);
                course.setName("Java Programming");
                course.setPrice(5000.0);

                when(courseService.searchCourseResponses("Java"))
                                .thenReturn(List.of(course));

                mockMvc.perform(get("/courses/search")
                                .param("name", "Java"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data[0].name")
                                                .value("Java Programming"));
        }

        // 20. PRICE FILTER - ABOVE

        @Test
        void testCoursesAbovePrice() throws Exception {

                CourseResponse course = new CourseResponse();
                course.setCid(1);
                course.setName("Spring Boot");
                course.setPrice(8000.0);

                when(courseService.getAbovePriceResponses(5000.0))
                                .thenReturn(List.of(course));

                mockMvc.perform(get("/courses/filter/above")
                                .param("price", "5000"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data[0].name")
                                                .value("Spring Boot"))
                                .andExpect(jsonPath("$.data[0].price").value(8000.0));
        }

        // 21. PRICE FILTER - BELOW

        @Test
        void testCoursesBelowPrice() throws Exception {

                CourseResponse course = new CourseResponse();
                course.setCid(2);
                course.setName("Python");
                course.setPrice(3000.0);

                when(courseService.getBelowPriceResponses(5000.0))
                                .thenReturn(List.of(course));

                mockMvc.perform(get("/courses/filter/below")
                                .param("price", "5000"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data[0].name")
                                                .value("Python"))
                                .andExpect(jsonPath("$.data[0].price").value(3000.0));
        }

        // 22. COMBINED SEARCH + PAGINATION + SORTING

        @Test
        void testSearchCoursesWithPagination() throws Exception {

                CourseResponse course = new CourseResponse();
                course.setCid(1);
                course.setName("Java Programming");
                course.setPrice(5000.0);

                Page<CourseResponse> page = new PageImpl<>(
                                List.of(course),
                                PageRequest.of(0, 5),
                                1);

                when(courseService.searchCourseResponsesWithPagination(
                                eq("Java"), any()))
                                .thenReturn(page);

                mockMvc.perform(get("/courses/search/page")
                                .param("name", "Java")
                                .param("page", "0")
                                .param("size", "5")
                                .param("sortBy", "name")
                                .param("direction", "asc"))
                                .andExpect(status().isOk())
                                .andExpect(jsonPath("$.success").value(true))
                                .andExpect(jsonPath("$.data.content[0].name")
                                                .value("Java Programming"))
                                .andExpect(jsonPath("$.data.totalElements").value(1));
        }

}
