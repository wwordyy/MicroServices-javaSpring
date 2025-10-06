package org.example.orderservice.service;

import org.example.orderservice.client.ProductClient;
import org.example.orderservice.model.Basket;
import org.example.orderservice.repository.BasketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class BasketService {

    private final BasketRepo basketRepo;

    @Autowired
    public BasketService(BasketRepo basketRepo) {
        this.basketRepo = basketRepo;
    }

    public Optional<Basket> findById(int id) {
        return basketRepo.findById(id);
    }

    @Transactional
    public Basket save(Basket basket) {
        return basketRepo.save(basket);
    }

    public Optional<Basket> findBasketByUserId(int userId) {

        return  basketRepo.findBasketByUser(userId);
    }






}
