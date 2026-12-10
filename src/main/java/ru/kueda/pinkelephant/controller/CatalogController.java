package ru.kueda.pinkelephant.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kueda.pinkelephant.service.CategoryService;
import ru.kueda.pinkelephant.service.ProductService;

@Controller
public class CatalogController {
    private final ProductService productService;
    private final CategoryService categoryService;
    
    public CatalogController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }
    
    @GetMapping("/catalog")
    public String catalog(@RequestParam(required = false) String q,
                          @RequestParam(required = false) Long categoryId, Model model) {
        model.addAttribute("products", productService.search(q, categoryId));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("q", q);
        model.addAttribute("selectedCategory", categoryId);
        return "catalog";
    }
    
    @GetMapping("/product/{id}")
    public String product(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "product";
    }
}