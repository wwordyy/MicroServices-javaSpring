package org.example.orderservice.service;

import org.example.orderservice.client.ProductClient;
import org.example.orderservice.dto.ProductClientDTO.ProductDTO;
import org.example.orderservice.dto.ProductServerDTO;
import org.example.orderservice.dto.RequestAddItemToBasketDTO;
import org.example.orderservice.model.Basket;
import org.example.orderservice.model.ProductInBasket;
import org.example.orderservice.repository.ProductInBasketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductInBasketService {

    private final ProductInBasketRepo productInBasketRepo;
    private final ProductClient productClient;
    private final BasketService basketService;

    @Autowired
    public ProductInBasketService(ProductInBasketRepo productInBasketRepo, ProductClient productClient, BasketService basketService) {
        this.productInBasketRepo = productInBasketRepo;
        this.productClient = productClient;
        this.basketService = basketService;
    }


    public List<Integer> findByBasket(Basket basket) {
        List<Integer> productsId = productInBasketRepo.findByBasket(basket).stream()
                .map(ProductInBasket::getProduct).collect(Collectors.toList());

        return productsId;
    }


    public List<ProductDTO> getProductsFromBasket(int idBasket)
    {
        Optional<Basket> basket = basketService.findById(idBasket);

        if (basket.isEmpty()){
            throw new RuntimeException("Basket not found");
        }

        List<Integer> productsId = findByBasket(basket.get());

        if (productsId.isEmpty()){
            throw new RuntimeException("Product not found");
        }

        List<ProductDTO> productDTOs = productClient.getProductsCurrentBasket(productsId);

        return productDTOs;


    }


    @Transactional
    public void save (RequestAddItemToBasketDTO data)
    {
        Optional<Basket> basket = basketService.findById(data.getBasketId());
        if (basket.isEmpty())
        {
            throw new RuntimeException("Basket not found");
        }

        Double price = getPriceProduct(data.getProductId());

        ProductInBasket productInBasket = new ProductInBasket(
                data.getProductId(),
                basket.get(),
                price
        );

        productInBasketRepo.save(productInBasket);

    }

    private Double getPriceProduct(int productId)
    {
        // Ходим за ценой товара в productService и сохраняем ее в ProductInBasket
        ProductDTO productDTO = productClient.getProductByIdForBasket(productId);
        return productDTO.getPrice();
    }


    @Transactional
    public void clearBasket(int idBasket)
    {
        List<ProductInBasket> productInBaskets = productInBasketRepo.findByBasketId(idBasket);
        productInBasketRepo.deleteAll(productInBaskets);

    }


    @Transactional
    public void deleteProductByBasketId(int idBasket, int productId)
    {
        List<ProductInBasket> productInBaskets = productInBasketRepo.findByBasketId(idBasket);

        for (ProductInBasket productInBasket : productInBaskets) {
            if (productInBasket.getProduct() == productId) {
                System.out.println("Deleting product: " + productInBasket);
                productInBasketRepo.delete(productInBasket);
                return;
            }
        }
        System.out.println("Product not found in basket for deletion");
    }


}
