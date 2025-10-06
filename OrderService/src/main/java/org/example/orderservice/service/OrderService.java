package org.example.orderservice.service;

import org.example.orderservice.model.Basket;
import org.example.orderservice.model.Cheque;
import org.example.orderservice.model.Order;
import org.example.orderservice.model.OrderStatus;
import org.example.orderservice.repository.OrderRepo;
import org.example.orderservice.repository.OrderStatusRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class OrderService {

    private final OrderRepo orderRepo;
    private final OrderStatusService orderStatusService;

    @Autowired
    public OrderService(OrderRepo orderRepo, OrderStatusService orderStatusService) {
        this.orderRepo = orderRepo;
        this.orderStatusService = orderStatusService;
    }


    public Optional<Order> findById(int id)
    {
        return orderRepo.findById(id);
    }

    @Transactional
    public Order save(Order order)
    {
        return orderRepo.save(order);
    }

    @Transactional
    public Order createOrder(Basket basket) {
        Optional<OrderStatus> status = orderStatusService.findById(1);

        if (status.isPresent()) {
            Order order = new Order(1, basket, status.get());
            order.setOrderDate(LocalDateTime.now());
            Order savedOrder = save(order);  // сохранить и получить сохраненный объект
            System.err.println("Заказ создался");
            return savedOrder;  // вернуть заказ
        }

        System.err.println(basket.toString());
        System.err.println("Order is null!");
        return null;
    }

}

