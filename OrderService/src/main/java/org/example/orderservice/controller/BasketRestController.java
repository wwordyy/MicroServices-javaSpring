package org.example.orderservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.orderservice.dto.ResponseBasketDTO;
import org.example.orderservice.model.Basket;
import org.example.orderservice.service.BasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@Tag(name = "Basket", description = "API для управления корзинами")
@RequestMapping("api/orders/basket")
public class BasketRestController {

    private final BasketService basketService;

    @Autowired
        public BasketRestController(BasketService basketService) {
            this.basketService = basketService;
        }

    @PostMapping()
    @Operation(summary = "Создание корзины для пользователя")
    public ResponseBasketDTO createBasket(@RequestHeader("X-User-Id") Integer userId)
    {
        Basket basket = new Basket();
        basket.setUser(userId);

        basketService.save(basket);

        ResponseBasketDTO response = new ResponseBasketDTO(basket.getId());

        System.out.println("Response: " + response);
        return response;

    }

    @GetMapping()
    @Operation(summary = "Получение корзины пользователя")
    public ResponseBasketDTO getBasket(@RequestHeader("X-User-Id") Integer userId)
    {
        Optional<Basket> basket = basketService.findBasketByUserId(userId);

        if (basket.isPresent())
        {
            return new ResponseBasketDTO(basket.get().getId());
        }

        return new ResponseBasketDTO(0); // Заглушка, надо обработать и выкинуть ошибку
    }







}
