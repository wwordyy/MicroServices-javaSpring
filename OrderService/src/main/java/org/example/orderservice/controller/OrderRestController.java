package org.example.orderservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.orderservice.model.Basket;
import org.example.orderservice.model.Order;
import org.example.orderservice.service.BasketService;
import org.example.orderservice.service.OrderService;
import org.example.orderservice.util.Calculate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "API для управления заказами")
public class OrderRestController {

    private final OrderService orderService;
    private final BasketService basketService;


    @Autowired
    public OrderRestController(OrderService orderService, BasketService basketService) {
        this.orderService = orderService;
        this.basketService = basketService;
    }

    @PostMapping("/basket/{id}")
    @Operation(summary = "Создать заказ по ID корзины")
    public ResponseEntity<?> createOrder(@PathVariable("id") int id)
    {
        Optional<Basket> basket = basketService.findById(id);

        if (!basket.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Basket not found");
        }

        Order order =  orderService.createOrder(basket.get());

        long sumOrder = Calculate.getSumOrder(id);

        Map<String, Object> response = new HashMap<>();

        response.put("sum", sumOrder);
        response.put("status", order.getStatus().getTitle());
        response.put("idOrder", order.getId());

        return ResponseEntity.ok(response);

    }

}
