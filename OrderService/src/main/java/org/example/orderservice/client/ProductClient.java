package org.example.orderservice.client;

import org.example.orderservice.dto.ProductClientDTO.ProductDTO;
import org.example.orderservice.dto.ProductServerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(
        name = "product-service",
        path = "api/products"
)
public interface ProductClient {

    @GetMapping("/{productId}")
    ProductDTO getProductByIdForBasket(@PathVariable("productId") int productId);

    @PostMapping("/basket")
    List<ProductDTO> getProductsCurrentBasket(@RequestBody List<Integer> productsId);
}
