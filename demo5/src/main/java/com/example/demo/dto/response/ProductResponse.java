package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {

    private Long id;

    private String name;

    private String sku;

    private String description;

    private Integer quantity;

    private Double price;

    private String category;

    private String brand;

    private String status;
}
