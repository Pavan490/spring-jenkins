package com.aws.product_aws.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  productId;
    private String productName;
    private double productPrice;
    private String productDescription;
    private LocalDateTime productCreateDate=LocalDateTime.now();
    private LocalDateTime productUpdateDate=LocalDateTime.now();
}
