package com.example.orderserviceproject.service;
import com.example.orderserviceproject.dto.OrderDTO;
import com.example.orderserviceproject.entity.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface OrderService {
    Order createOrder(OrderDTO request);

    List<Order> getAllOrders();

    Optional<Order> getOrderById(Long orderId);

    void deleteOrder(Long orderId);
}
