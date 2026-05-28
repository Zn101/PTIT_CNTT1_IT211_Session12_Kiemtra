package com.example.demo.service;

import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public interface ProductService {
    ProductResponse create(ProductRequest request);

    Page<ProductResponse> getAll(int page, int size);

    ProductResponse getById(Long id);

    Page<ProductResponse> search(String keyword, int page, int size);

    ProductResponse update(Long id, ProductRequest request);

    void delete(Long id);
}
