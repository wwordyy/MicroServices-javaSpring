package org.example.orderservice.util;

import org.example.orderservice.dto.ProductClientDTO.ProductDTO;
import org.example.orderservice.service.ProductInBasketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Calculate {

    private static ProductInBasketService productInBasketService;

    @Autowired
    public Calculate(ProductInBasketService productInBasketService) {
        this.productInBasketService = productInBasketService;
    }

    public static Long getSumOrder(int basketId)
    {
        long sum = 0;

        List<ProductDTO> productDTOS = productInBasketService.getProductsFromBasket(basketId);

        for (ProductDTO productDTO : productDTOS) {
            sum += productDTO.getPrice();
        }

        return sum;
    }
}
