package ru.kueda.pinkelephant.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kueda.pinkelephant.model.Product;
import ru.kueda.pinkelephant.service.*;
import jakarta.servlet.http.HttpSession;

@Controller @RequestMapping("/admin")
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
    
    @PostMapping("/products/save")
    public String save(@ModelAttribute Product product, HttpSession session) {
        if (session.getAttribute("admin") == null) return "redirect:/admin/login";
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