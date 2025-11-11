package org.example.orderservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.orderservice.dto.ProductClientDTO.ProductDTO;
import org.example.orderservice.dto.RequestAddItemToBasketDTO;
import org.example.orderservice.model.Basket;
import org.example.orderservice.service.ProductInBasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders/basket")
@Tag(name = "ProductInBasket", description = "API для управления товарами в корзине")
public class ProductInBasketController {

    private final ProductInBasketService productInBasketService;

    @Autowired
    public ProductInBasketController(ProductInBasketService productInBasketService) {
        this.productInBasketService = productInBasketService;
    }


    @PostMapping("/item")
    @Operation(summary = "Добавить товар в корзину")
    public ResponseEntity<?> addItemToBasket(@RequestBody @Valid RequestAddItemToBasketDTO data,
                                             BindingResult bindingResult)
    {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body(bindingResult.getFieldError().getDefaultMessage());
        }

        productInBasketService.save(data);

        return ResponseEntity.ok().build();

    }

    @GetMapping("/products/{basketId}")
    @Operation(summary = "Получить список товаров в корзине")
    public ResponseEntity<?> getProductsInBasket(@PathVariable("basketId") int basketId) {

        List<ProductDTO> productDTOs = productInBasketService.getProductsFromBasket(basketId);

        return ResponseEntity.ok().body(productDTOs);

    }


    @DeleteMapping("/{basketId}/products/{productId}/delete")
    @Operation(summary = "Удалить товар из корзины")
    public ResponseEntity<?> deleteProductFromBasket(@PathVariable("basketId") int basketId,
                                                     @PathVariable("productId") int productId) {
        productInBasketService.deleteProductByBasketId(basketId, productId);
        return ResponseEntity.ok().build();
    }

}
