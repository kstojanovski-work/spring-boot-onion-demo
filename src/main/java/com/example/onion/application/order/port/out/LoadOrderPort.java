package com.example.onion.application.order.port.out;

import com.example.onion.domain.model.Order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoadOrderPort {

    Optional<Order> loadOrder(UUID orderId);

    List<Order> loadOrders();
}
