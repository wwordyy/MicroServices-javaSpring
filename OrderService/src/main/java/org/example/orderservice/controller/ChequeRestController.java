package org.example.orderservice.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.orderservice.dto.EmailDTO;
import org.example.orderservice.model.Basket;
import org.example.orderservice.model.Cheque;
import org.example.orderservice.service.BasketService;
import org.example.orderservice.service.ChequeService;
import org.example.orderservice.service.ProductInBasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Cheque", description = "API для обработки оплаты и создания чеков")
public class ChequeRestController {

    private final ChequeService chequeService;
    private final ProductInBasketService productInBasketService;

    @Autowired
    public ChequeRestController(ChequeService chequeService, ProductInBasketService productInBasketService) {
        this.chequeService = chequeService;
        this.productInBasketService = productInBasketService;
    }

    @PostMapping("/{orderId}/cheque")
    @Operation(summary = "Оплата заказа и создание чека")
    public ResponseEntity<?> payOrder(@PathVariable("orderId") int orderId, @RequestBody @Valid EmailDTO emailDTO)
    {
       Cheque cheque = chequeService.save(
                chequeService.createCheque(orderId)
        );

       chequeService.sendEmail(emailDTO.getEmailAddress(), cheque);

       productInBasketService.clearBasket(cheque.getOrder().getBasket().getId());


        return ResponseEntity.ok().build();


    }


}
