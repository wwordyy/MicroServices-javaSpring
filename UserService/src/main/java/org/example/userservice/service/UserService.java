package org.example.userservice.service;

import org.example.userservice.client.BasketClient;
import org.example.userservice.dto.BasketDTO;
import org.example.userservice.dto.ResponseBasketDTO;
import org.example.userservice.model.User;
import org.example.userservice.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class UserService {

    private final UserRepo userRepo;

    private final RoleService roleService;

    private final BasketClient basketClient;


    @Autowired
    public UserService(UserRepo userRepo, RoleService roleService, BasketClient basketClient) {
        this.userRepo = userRepo;
        this.roleService = roleService;
        this.basketClient = basketClient;
    }


    public Optional<User> findById(int id)
    {
        return userRepo.findById(id);
    }

    public Optional<User> findByUsername(String username)
    {
        return userRepo.findByUsername(username);
    }


    @Transactional
    public User save(User user)
    {
        user.setRole(roleService.findByTitle("user").get());

        return userRepo.save(user);
    }

    public ResponseBasketDTO getBasketForUser(int userId)
    {
        return basketClient.getBasket(userId);
    }

    public ResponseBasketDTO createBasketForUser(User user)
    {
        System.out.println("USER ID: " + user.getId());
        return basketClient.createBasket(user.getId());

    }
}
