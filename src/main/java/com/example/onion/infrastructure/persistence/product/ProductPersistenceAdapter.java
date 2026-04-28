package com.example.onion.infrastructure.persistence.product;

import com.example.onion.application.order.port.out.ProductCatalogPort;
import com.example.onion.application.product.port.out.LoadProductPort;
import com.example.onion.infrastructure.persistence.product.jpa.ProductJpaEntity;
import com.example.onion.infrastructure.persistence.product.jpa.SpringDataProductRepository;
import com.example.onion.domain.model.Money;
import com.example.onion.domain.model.Product;
import org.springframework.stereotype.Component;

import java.util.Currency;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Component
class ProductPersistenceAdapter implements ProductCatalogPort, LoadProductPort {

    private final SpringDataProductRepository repository;

    ProductPersistenceAdapter(SpringDataProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Product> findProduct(UUID productId) {
        return loadProduct(productId);
    }

    @Override
    public Optional<Product> loadProduct(UUID productId) {
        return repository.findById(Objects.requireNonNull(productId, "productId must not be null"))
                .map(this::toDomain);
    }

    private Product toDomain(ProductJpaEntity entity) {
        return new Product(
                entity.getId(),
                entity.getName(),
                new Money(entity.getPriceAmount(), Currency.getInstance(entity.getPriceCurrency()))
        );
    }
}
