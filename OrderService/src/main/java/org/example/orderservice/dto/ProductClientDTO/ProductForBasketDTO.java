package org.example.orderservice.dto.ProductClientDTO;

public class ProductForBasketDTO {

    private Integer productId;

    private Long price;

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }
}
