package ru.kueda.pinkelephant.service;
import org.springframework.stereotype.Service;
import ru.kueda.pinkelephant.dto.CartItem;
import ru.kueda.pinkelephant.model.Product;
import jakarta.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class CartService {
    private static final String CART_KEY = "cart";

    @SuppressWarnings("unchecked")
    public Map<Long, CartItem> getCart(HttpSession session) {
        Object c = session.getAttribute(CART_KEY);
        if (c == null) {
            c = new LinkedHashMap<Long, CartItem>();
            session.setAttribute(CART_KEY, c);
        }
        return (Map<Long, CartItem>) c;
    }

    public void add(HttpSession session, Product p, int qty) {
        Map<Long, CartItem> cart = getCart(session);
        CartItem item = cart.getOrDefault(p.getId(), new CartItem(p, 0));
        item.setQuantity(item.getQuantity() + qty);
        cart.put(p.getId(), item);
    }

    public void remove(HttpSession session, Long productId) { 
        getCart(session).remove(productId); 
    }
    
    public void clear(HttpSession session) { 
        getCart(session).clear(); 
    }
    
    public BigDecimal total(HttpSession session) {
        return getCart(session).values().stream()
            .map(CartItem::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}