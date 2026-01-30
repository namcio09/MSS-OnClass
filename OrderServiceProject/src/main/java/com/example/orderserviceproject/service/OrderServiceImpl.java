package com.example.orderserviceproject.service;

import com.example.orderserviceproject.dto.AccountDTO;
import com.example.orderserviceproject.dto.OrchidDTO;
import com.example.orderserviceproject.dto.OrderDTO;
import com.example.orderserviceproject.dto.OrderDetailDTO;
import com.example.orderserviceproject.entity.Order;
import com.example.orderserviceproject.entity.OrderDetail;
import com.example.orderserviceproject.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService{
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrchidService orchidClient;
    @Autowired
    private AccountService accountClient;

    @Override
    public Order createOrder(OrderDTO request) {
        AccountDTO accountDTO = accountClient.getAccount(request.getAccountId());

        Order order = new Order();
        order.setOrderDate(LocalDateTime.now());
        order.setOrderDetails(new ArrayList<>());
        order.setAccountId(accountDTO.getAccountId());
        order.setOrderStatus(request.getOrderStatus());

        double total = 0;

        for (OrderDetailDTO detail : request.getDetails()) {
            OrchidDTO orchid = orchidClient.getOrchid(detail.getOrchidId());

            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setOrchidId(orchid.getOrchidId());
            orderDetail.setQuantity(detail.getQuantity());
            orderDetail.setPrice(orchid.getPrice());

            total += orderDetail.getPrice() * orderDetail.getQuantity();
            order.getOrderDetails().add(orderDetail);
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Optional<Order> getOrderById(Long orderId) {
        return orderRepository.findById(orderId);
    }

    @Override
    public void deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }

}
