package ru.kueda.pinkelephant.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.kueda.pinkelephant.dto.CartItem;
import ru.kueda.pinkelephant.model.Order;
import ru.kueda.pinkelephant.model.OrderItem;
import ru.kueda.pinkelephant.model.Product;
import ru.kueda.pinkelephant.repository.OrderRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductService productService;
    
    public OrderService(OrderRepository orderRepository, ProductService productService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
    }

    @Transactional
    public Order saveOrder(String name, String phone, String address,
                           Map<Long, CartItem> cart, BigDecimal total) {
        Order order = new Order();
        order.setCustomerName(name);
        order.setPhone(phone);
        order.setAddress(address);
        order.setTotal(total);
        
        for (CartItem ci : cart.values()) {
            OrderItem oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(ci.getProduct());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getProduct().getPrice());
            order.getItems().add(oi);
            
            Product p = ci.getProduct();
            p.setStock(p.getStock() - ci.getQuantity());
            productService.save(p);
        }
        return orderRepository.save(order);
    }
    
    public List<Order> findAll() { return orderRepository.findAll(); }
}