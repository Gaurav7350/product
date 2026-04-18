package com.product.service;

import com.product.dto.ProductResponseDto;
import com.product.entity.Product;
import com.product.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductServiceImpl.class);

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<ProductResponseDto> getProducts(String name, Double minPrice, Double maxPrice,
                                                String color, String brand, String sortedBy,
                                                String sortDirection) {


        logger.debug("Filters -> name: {}, minPrice: {}, maxPrice: {}, color: {}, brand: {}, sortedBy: {}, sortDirection: {}",
                name, minPrice, maxPrice, color, brand, sortedBy, sortDirection);

        Sort sort = Sort.by(
                sortDirection.equalsIgnoreCase("desc") ?
                        Sort.Direction.DESC : Sort.Direction.ASC,
                sortedBy != null ? sortedBy : "id"
        );

        List<Product> products = productRepository.findProducts(
                name, minPrice, maxPrice, color, brand, sort
        );

        logger.info("Fetched {} products from database", products.size());

        return products.stream().map(this::mapToDto).toList();
    }

    @Override
    public Page<ProductResponseDto> getProductsWithPagination(
            String name,
            Double minPrice,
            Double maxPrice,
            String color,
            String brand,
            String sortedBy,
            String sortDirection,
            int page,
            int size) {

        logger.debug("Pagination -> page: {}, size: {}", page, size);

        Sort sort = Sort.by(
                sortDirection.equalsIgnoreCase("desc") ?
                        Sort.Direction.DESC : Sort.Direction.ASC,
                sortedBy != null ? sortedBy : "id"
        );

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> productPage = productRepository.findProductsWithPagination(
                name, minPrice, maxPrice, color, brand, pageable
        );

        logger.info("Fetched {} products (paginated)", productPage.getNumberOfElements());

        return productPage.map(this::mapToDto);
    }

    private ProductResponseDto mapToDto(Product p) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setColor(p.getColor());
        dto.setBrand(p.getBrand());
        return dto;
    }
}