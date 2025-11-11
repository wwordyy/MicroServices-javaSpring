package org.example.orderservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductServerDTO {

    @JsonProperty("id")
    private Integer productId;

    private Double price;




    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
