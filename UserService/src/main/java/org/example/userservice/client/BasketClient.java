package org.example.userservice.client;

import org.example.userservice.dto.BasketDTO;
import org.example.userservice.dto.ResponseBasketDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "order-service",
        path = "api/orders/basket"
)
public interface BasketClient {

    @PostMapping()
    ResponseBasketDTO createBasket(@RequestHeader("X-User-Id") Integer userId);

    @GetMapping()
    ResponseBasketDTO getBasket(@RequestHeader("X-User-Id") Integer userId);
}
