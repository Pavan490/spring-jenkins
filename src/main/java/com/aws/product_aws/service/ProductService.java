package com.aws.product_aws.service;

import com.aws.product_aws.dto.ProductRequest;
import com.aws.product_aws.entity.Product;
import com.aws.product_aws.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public Product createProduct(ProductRequest productRequest) {
        Product product = new Product();
        product.setProductName(productRequest.getProductName());
        product.setProductPrice(productRequest.getProductPrice());
        product.setProductDescription(productRequest.getProductDescription());
        return productRepository.save(product);
    }

}
