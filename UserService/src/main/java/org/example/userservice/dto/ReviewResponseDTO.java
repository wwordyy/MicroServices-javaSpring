package org.example.userservice.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class ReviewResponseDTO {

    @NotNull
    @Size(min = 3)
    private String text;

    @NotNull
    private Double rating;

    private List<UserDTO> users = new ArrayList<>();

    public List<UserDTO> getUsers() {
        return users;
    }

    public void setUsers(List<UserDTO> users) {
        this.users = users;
    }

    public @NotNull Double getRating() {
        return rating;
    }

    public void setRating(@NotNull Double rating) {
        this.rating = rating;
    }

    public @NotNull @Size(min = 3) String getText() {
        return text;
    }

    public void setText(@NotNull @Size(min = 3) String text) {
        this.text = text;
    }
}
