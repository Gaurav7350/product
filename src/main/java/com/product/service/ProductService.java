package com.product.service;

import com.product.dto.ProductResponseDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    List<ProductResponseDto> getProducts(

            String name,
            Double minPrice,
            Double maxPrice,
            String color,
            String brand,
            String sortedBy,
            String sortDirection
    );

    Page<ProductResponseDto> getProductsWithPagination(

            String name,
            Double minPrice,
            Double maxPrice,
            String color,
            String brand,
            String sortedBy,
            String sortDirection,
            int page,
            int size
    );
}
