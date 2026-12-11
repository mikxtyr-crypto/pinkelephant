package ru.kueda.pinkelephant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.kueda.pinkelephant.model.Product;
import ru.kueda.pinkelephant.service.*;
import jakarta.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final ProductService productService;
    private final OrderService orderService;
    private final AuthService authService;

    public AdminController(ProductService productService, OrderService orderService, AuthService authService) {
        this.productService = productService;
        this.orderService = orderService;
        this.authService = authService;
    }

    @GetMapping("/login")
    public String loginForm() { return "admin/login"; }

    @PostMapping("/login")
    public String login(@RequestParam String login, @RequestParam String password, HttpSession session, Model model) {
        if (authService.check(login, password)) {
            session.setAttribute("admin", true);
            return "redirect:/admin/products";
        }
        model.addAttribute("error", "Неверный логин или пароль");
        return "admin/login";
    }

    @GetMapping("/products")
    public String products(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
        model.addAttribute("products", productService.findAll());
        return "admin/products";
    }

    @GetMapping("/products/new")
    public String newForm(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
        model.addAttribute("product", new Product());
        return "admin/product-form";
    }

    // НОВЫЙ МЕТОД: Открывает форму для редактирования существующего товара
    @GetMapping("/products/edit/{id}")
    public String editForm(@PathVariable Long id, HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
        model.addAttribute("product", productService.findById(id));
        return "admin/product-form";
    }

    @PostMapping("/products/save")
    public String save(@ModelAttribute Product product, 
                       @RequestParam(value = "file", required = false) MultipartFile file,
                       HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";

        // Если пользователь загрузил файл с компьютера
        if (file != null && !file.isEmpty()) {
            try {
                File uploadDir = new File("uploads");
                if (!uploadDir.exists()) uploadDir.mkdirs();
                
                String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
                File dest = new File(uploadDir, fileName);
                file.transferTo(dest);
                
                product.setImageUrl("/uploads/" + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Если файл не загружен и URL пустой, ставим заглушку
            if (product.getImageUrl() == null || product.getImageUrl().isBlank()) {
                product.setImageUrl("https://via.placeholder.com/300x300?text=No+Image");
            }
        }
        
        productService.save(product);
        return "redirect:/admin/products";
    }

    @PostMapping("/products/delete")
    public String delete(@RequestParam Long id, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
        productService.delete(id);
        return "redirect:/admin/products";
    }

    @GetMapping("/orders")
    public String orders(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
        model.addAttribute("orders", orderService.findAll());
        return "admin/orders";
    }
}