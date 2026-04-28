package com.example.onion.application.order.port.out;

import com.example.onion.domain.model.Product;

import java.util.Optional;
import java.util.UUID;

public interface ProductCatalogPort {

    Optional<Product> findProduct(UUID productId);
}
