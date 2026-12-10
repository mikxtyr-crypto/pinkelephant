package ru.kueda.pinkelephant.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.kueda.pinkelephant.service.CartService;
import ru.kueda.pinkelephant.service.OrderService;
import jakarta.servlet.http.HttpSession;

@Controller @RequestMapping("/checkout")
public class OrderController {
    private final CartService cartService;
    private final OrderService orderService;
    
    public OrderController(CartService cartService, OrderService orderService) {
        this.cartService = cartService;
        this.orderService = orderService;
    }
    
    @GetMapping
    public String form(HttpSession session, Model model) {
        if (cartService.getCart(session).isEmpty()) return "redirect:/cart";
        model.addAttribute("total", cartService.total(session));
        return "checkout";
    }
    
    @PostMapping
    public String submit(@RequestParam String name, @RequestParam String phone,
                         @RequestParam String address, HttpSession session, Model model) {
        if (name.isBlank() || phone.isBlank() || address.isBlank()) {
            model.addAttribute("error", "Заполните все поля");
            model.addAttribute("total", cartService.total(session));
            return "checkout";
        }
        if (cartService.getCart(session).isEmpty()) {
            model.addAttribute("error", "Корзина пуста");
            return "checkout";
        }
        orderService.saveOrder(name, phone, address, cartService.getCart(session), cartService.total(session));
        cartService.clear(session);
        return "order-success";
    }
}