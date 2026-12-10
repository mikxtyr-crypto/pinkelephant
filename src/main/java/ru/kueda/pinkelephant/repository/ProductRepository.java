package ru.kueda.pinkelephant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.kueda.pinkelephant.model.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategoryId(Long categoryId);
}