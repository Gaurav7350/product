package com.product.controller;

import com.product.dto.ProductResponseDto;
import com.product.encrypt.DecryptRequest;
import com.product.encrypt.EncryptResponse;
import com.product.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
//@DecryptRequest
//@EncryptResponse
public class ProductController {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductController.class);

    @Autowired
    private ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getProducts(

            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String brand,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection) {

        logger.info("GET /api/products called with filters -> name: {}, minPrice: {}, maxPrice: {}, color: {}, brand: {}, sortBy: {}, sortDirection: {}",
                name, minPrice, maxPrice, color, brand, sortBy, sortDirection);

        List<ProductResponseDto> products =
                productService.getProducts(name, minPrice, maxPrice, color, brand, sortBy, sortDirection);

        logger.info("Fetched {} products successfully", products.size());

        return ResponseEntity.ok(products);
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<ProductResponseDto>> getProductsWithPagination(

            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String color,
            @RequestParam(required = false) String brand,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDirection,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        logger.info("GET /api/products/paged called with pagination");

        Page<ProductResponseDto> products =
                productService.getProductsWithPagination(
                        name, minPrice, maxPrice, color, brand,
                        sortBy, sortDirection, page, size
                );

        return ResponseEntity.ok(products);
    }
}