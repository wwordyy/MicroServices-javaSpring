package org.example.userservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ResponseClientUserDTO {
    @Size(min = 3, max = 50)
    @NotNull
    private String username;

    @Size(min = 3, max = 50)
    @NotNull
    private String password;

    @NotNull
    private Integer basketId;


    public ResponseClientUserDTO(String username, String password, Integer basketId) {
        this.username = username;
        this.password = password;
        this.basketId = basketId;
    }

    public @Size(min = 3, max = 50) String getPassword() {
        return password;
    }

    public void setPassword(@Size(min = 3, max = 50) String password) {
        this.password = password;
    }

    public @Size(min = 3, max = 50) String getUsername() {
        return username;
    }

    public void setUsername(@Size(min = 3, max = 50) String username) {
        this.username = username;
    }

    public @NotNull Integer getBasketId() {
        return basketId;
    }

    public void setBasketId(@NotNull Integer basketId) {
        this.basketId = basketId;
    }
}
