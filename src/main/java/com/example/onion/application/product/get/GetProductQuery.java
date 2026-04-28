package com.example.onion.application.product.get;

import com.example.onion.application.product.model.ProductView;

import java.util.UUID;

public interface GetProductQuery {

    ProductView getProduct(UUID productId);
}
