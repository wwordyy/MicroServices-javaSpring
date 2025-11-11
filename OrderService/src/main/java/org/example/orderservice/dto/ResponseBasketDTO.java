package org.example.orderservice.dto;

import jakarta.validation.constraints.NotNull;

public class ResponseBasketDTO {


    @NotNull
    private Integer basketId;

    public ResponseBasketDTO() {}

    public ResponseBasketDTO(Integer basketId) {
        this.basketId = basketId;
    }


    public Integer getBasketId() {
        return basketId;
    }

    public void setBasketId(Integer basketId) {
        this.basketId = basketId;
    }
}
