package com.aws.product_aws.controller;

import com.aws.product_aws.dto.ProductRequest;
import com.aws.product_aws.entity.Product;
import com.aws.product_aws.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/add")
    public ResponseEntity<Product> addProduct(ProductRequest productRequest){
        return ResponseEntity.ok(productService.createProduct(productRequest));
    }

}
