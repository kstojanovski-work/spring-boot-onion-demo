package com.example.onion.application.product.get;

import com.example.onion.application.product.model.ProductView;
import com.example.onion.application.product.port.out.LoadProductPort;
import com.example.onion.domain.exception.ProductNotFoundException;

import java.util.UUID;

public class GetProductService implements GetProductQuery {

    private final LoadProductPort loadProductPort;

    public GetProductService(LoadProductPort loadProductPort) {
        this.loadProductPort = loadProductPort;
    }

    @Override
    public ProductView getProduct(UUID productId) {
        return loadProductPort.loadProduct(productId)
                .map(ProductView::from)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}
