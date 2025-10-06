package org.example.orderservice.repository;

import org.example.orderservice.model.Basket;
import org.example.orderservice.model.ProductInBasket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductInBasketRepo extends JpaRepository<ProductInBasket, Integer> {

    List<ProductInBasket> findByBasket(Basket basket);

    List<ProductInBasket> findByBasketId(Integer id);
}
