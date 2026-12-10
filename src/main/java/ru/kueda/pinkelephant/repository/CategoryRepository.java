package ru.kueda.pinkelephant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.kueda.pinkelephant.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {}