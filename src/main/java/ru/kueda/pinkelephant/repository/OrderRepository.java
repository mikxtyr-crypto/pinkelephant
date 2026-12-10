package ru.kueda.pinkelephant.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.kueda.pinkelephant.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}