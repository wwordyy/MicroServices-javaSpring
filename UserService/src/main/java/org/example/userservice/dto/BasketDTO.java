package org.example.userservice.dto;

import jakarta.validation.constraints.NotNull;

public class BasketDTO {

    @NotNull
    private Integer userId;

    public BasketDTO(){}

    public BasketDTO(int userId) {
        this.userId = userId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

}
