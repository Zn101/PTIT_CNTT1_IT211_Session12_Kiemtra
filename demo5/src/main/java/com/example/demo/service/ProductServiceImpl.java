package com.example.demo.service;

import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;

    @Override
    public ProductResponse create(ProductRequest request) {
        Product product = new Product();

        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setDescription(request.getDescription());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setStatus(request.getStatus());

        Product savedProduct = repository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    public Page<ProductResponse> getAll(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Product> productPage =
                repository.findByDeletedFalse((java.awt.print.Pageable) pageable);

        List<ProductResponse> responses =
                productPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList();

        return new PageImpl<>(
                responses,
                pageable,
                productPage.getTotalElements()
        );
    }

    @Override
    public ProductResponse getById(Long id) {

        Product product = repository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public Page<ProductResponse> search(
            String keyword,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Product> productPage =
                repository
                        .findByNameContainingIgnoreCaseAndDeletedFalse(
                                keyword,
                                (java.awt.print.Pageable) pageable
                        );

        if (productPage.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        List<ProductResponse> responses =
                productPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList();

        return new PageImpl<>(
                responses,
                pageable,
                productPage.getTotalElements()
        );
    }

    @Override
    public ProductResponse update(
            Long id,
            ProductRequest request
    ) {

        Product product = repository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setName(request.getName());
        product.setSku(request.getSku());
        product.setDescription(request.getDescription());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        product.setCategory(request.getCategory());
        product.setBrand(request.getBrand());
        product.setStatus(request.getStatus());

        Product updatedProduct = repository.save(product);

        return mapToResponse(updatedProduct);
    }

    @Override
    public void delete(Long id) {

        Product product = repository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        product.setDeleted(true);

        repository.save(product);
    }

    private ProductResponse mapToResponse(Product product) {

        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setSku(product.getSku());
        response.setDescription(product.getDescription());
        response.setQuantity(product.getQuantity());
        response.setPrice(product.getPrice());
        response.setCategory(product.getCategory());
        response.setBrand(product.getBrand());
        response.setStatus(product.getStatus());

        return response;
    }
}