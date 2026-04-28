package com.example.onion.application.order.place;

import com.example.onion.application.order.model.OrderView;
import com.example.onion.application.order.port.out.OrderNumberGeneratorPort;
import com.example.onion.application.order.port.out.ProductCatalogPort;
import com.example.onion.application.order.port.out.SaveOrderPort;
import com.example.onion.domain.exception.DomainException;
import com.example.onion.domain.exception.ProductNotFoundException;
import com.example.onion.domain.model.Order;
import com.example.onion.domain.model.OrderLine;
import com.example.onion.domain.model.Product;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

public class PlaceOrderService implements PlaceOrderUseCase {

    private final ProductCatalogPort productCatalogPort;
    private final SaveOrderPort saveOrderPort;
    private final OrderNumberGeneratorPort orderNumberGeneratorPort;
    private final Clock clock;

    public PlaceOrderService(
            ProductCatalogPort productCatalogPort,
            SaveOrderPort saveOrderPort,
            OrderNumberGeneratorPort orderNumberGeneratorPort,
            Clock clock
    ) {
        this.productCatalogPort = productCatalogPort;
        this.saveOrderPort = saveOrderPort;
        this.orderNumberGeneratorPort = orderNumberGeneratorPort;
        this.clock = clock;
    }

    @Override
    public OrderView placeOrder(PlaceOrderCommand command) {
        validate(command);

        List<OrderLine> lines = command.items().stream()
                .map(this::toOrderLine)
                .toList();

        Order order = Order.place(
                orderNumberGeneratorPort.nextOrderNumber(),
                command.customerEmail(),
                lines,
                Instant.now(clock)
        );

        return OrderView.from(saveOrderPort.saveOrder(order));
    }

    private OrderLine toOrderLine(PlaceOrderCommand.Item item) {
        Product product = productCatalogPort.findProduct(item.productId())
                .orElseThrow(() -> new ProductNotFoundException(item.productId()));

        return new OrderLine(product.id(), product.name(), item.quantity(), product.price());
    }

    private static void validate(PlaceOrderCommand command) {
        if (command == null) {
            throw new DomainException("command must not be null");
        }
        if (command.items() == null || command.items().isEmpty()) {
            throw new DomainException("An order must contain at least one item");
        }
    }
}
