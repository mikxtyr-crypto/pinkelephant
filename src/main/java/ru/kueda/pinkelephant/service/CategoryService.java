package ru.kueda.pinkelephant.service;
import org.springframework.stereotype.Service;
import ru.kueda.pinkelephant.model.Category;
import ru.kueda.pinkelephant.repository.CategoryRepository;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repo;
    
    public CategoryService(CategoryRepository repo) { 
        this.repo = repo; 
    }
    
    public List<Category> findAll() { return repo.findAll(); }
}