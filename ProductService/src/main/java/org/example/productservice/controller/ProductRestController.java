package org.example.productservice.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.productservice.dto.ProductDTO;
import org.example.productservice.model.Product;
import org.example.productservice.service.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "API для управления товарами")
public class ProductRestController {

    private final ModelMapper modelMapper;
    private final ProductService productService;


    @Autowired
    public ProductRestController(ModelMapper modelMapper, ProductService productService) {
        this.modelMapper = modelMapper;
        this.productService = productService;
    }

    @GetMapping
    @Operation(summary = "Получить все товары")
    public ResponseEntity<?> getAllProducts() {

        return new ResponseEntity<>(productService.findAll().stream()
                .map(this::convertFrom)
                .collect(Collectors.toSet()), HttpStatus.OK); // 'Set' because product is unique

    }

    @GetMapping("/find/{id}")
    @Operation(summary = "Получить товар по ID")
    public ResponseEntity<?> getProductById(@PathVariable("id") int id) {
        Optional<Product> product = productService.findById(id);

        if (product.isPresent()) {
            ProductDTO productDTO = convertFrom(product.get());

            return new ResponseEntity<>(productDTO, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);


    }

    @GetMapping("/{productId}")
    @Operation(summary = "Получить товар корзины по ID")
    public ProductDTO getProductByIdForBasket(@PathVariable("productId") int productId)
    {
        System.out.println("Product id: " + productId);


        Optional<Product> product = productService.findById(productId);
        if (product.isPresent()) {
            ProductDTO productDTO = convertFrom(product.get());

            System.out.println("Price: " + productDTO.getPrice());

            return productDTO;
        }

        System.out.println("ВЕрнул Null");
        return null;
    }


    @PostMapping("/basket")
    @Operation(summary = "Получить список товаров по списку ID")
    public  List<ProductDTO>  getProductsCurrentBasket(@RequestBody List<Integer> productsId){

        List<Product> products = productService.getProductsCurrentBasket(productsId);

        return products.stream().map(this::convertFrom).collect(Collectors.toList());

    }


    @PostMapping
    @Operation(summary = "Создать новый товар")
    public ResponseEntity<?> createProduct(@RequestBody @Valid ProductDTO productDTO,
                                           BindingResult bindingResult) {

        Product product = convertFrom(productDTO);

        if (bindingResult.hasErrors()) {
            return new ResponseEntity<>(bindingResult.getAllErrors(), HttpStatus.BAD_REQUEST);
        }

        productService.save(product);
        return new ResponseEntity<>(productDTO, HttpStatus.CREATED);
    }



    private ProductDTO convertFrom(Product product) {
        return modelMapper.map(product, ProductDTO.class);
    }

    private Product convertFrom(ProductDTO productDTO) {
        return modelMapper.map(productDTO, Product.class);
    }
}
