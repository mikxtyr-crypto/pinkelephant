package ru.kueda.pinkelephant.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kueda.pinkelephant.service.CartService;
import ru.kueda.pinkelephant.service.ProductService;
import jakarta.servlet.http.HttpSession;

@Controller @RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final ProductService productService;
    
    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }
    
    @GetMapping
    public String view(HttpSession session, Model model) {
        model.addAttribute("items", cartService.getCart(session).values());
        model.addAttribute("total", cartService.total(session));
        return "cart";
    }
    
    @PostMapping("/add")
    public String add(@RequestParam Long productId, @RequestParam(defaultValue = "1") int quantity, HttpSession session) {
        try { 
            cartService.add(session, productService.findById(productId), quantity); 
        } catch (RuntimeException ignored) { }
        return "redirect:/cart";
    }
    
    @PostMapping("/remove")
    public String remove(@RequestParam Long productId, HttpSession session) {
        cartService.remove(session, productId);
        return "redirect:/cart";
    }
}