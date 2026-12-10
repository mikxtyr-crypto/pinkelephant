package ru.kueda.pinkelephant.service;
import org.springframework.stereotype.Service;
import ru.kueda.pinkelephant.model.Product;
import ru.kueda.pinkelephant.repository.ProductRepository;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;
    
    public ProductService(ProductRepository repo) { 
        this.repo = repo; 
    }
    
    public List<Product> findAll() { return repo.findAll(); }
    
    public Product findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Товар не найден"));
    }
    
    public Product save(Product p) { return repo.save(p); }
    public void delete(Long id) { repo.deleteById(id); }
    
    public List<Product> search(String name, Long categoryId) {
        if (name != null && !name.isBlank()) return repo.findByNameContainingIgnoreCase(name);
        if (categoryId != null) return repo.findByCategoryId(categoryId);
        return repo.findAll();
    }
}