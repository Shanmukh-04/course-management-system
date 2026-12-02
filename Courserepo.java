
package springboot_rest_mysql_app.demo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Courserepo extends JpaRepository<Course, Integer> {

    // Pagination
    Page<Course> findAll(Pageable pageable);

    // Search
    List<Course> findByNameContainingIgnoreCase(String name);

    // Filtering
    List<Course> findByPriceGreaterThan(Double price);

    List<Course> findByPriceLessThan(Double price);

    Page<Course> findByNameContainingIgnoreCase(
        String name, Pageable pageable);
}
