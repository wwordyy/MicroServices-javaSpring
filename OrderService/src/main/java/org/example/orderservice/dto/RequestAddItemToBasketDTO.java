package org.example.orderservice.dto;

import jakarta.validation.constraints.NotNull;

public class RequestAddItemToBasketDTO {

    @NotNull
    private Integer basketId;

    @NotNull
    private Integer productId;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Integer getBasketId() {
        return basketId;
    }

    public void setBasketId(Integer basketId) {
        this.basketId = basketId;
    }

}
