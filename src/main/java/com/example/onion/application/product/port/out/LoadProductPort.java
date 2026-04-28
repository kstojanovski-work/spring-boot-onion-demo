package com.example.onion.application.product.port.out;

import com.example.onion.domain.model.Product;

import java.util.Optional;
import java.util.UUID;

public interface LoadProductPort {

    Optional<Product> loadProduct(UUID productId);
}
