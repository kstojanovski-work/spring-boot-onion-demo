package com.example.onion.application.order.get;

import com.example.onion.application.order.model.OrderView;
import com.example.onion.application.order.port.out.LoadOrderPort;
import com.example.onion.domain.exception.OrderNotFoundException;
import com.example.onion.domain.model.Order;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class GetOrderService implements GetOrderQuery {

    private final LoadOrderPort loadOrderPort;

    public GetOrderService(LoadOrderPort loadOrderPort) {
        this.loadOrderPort = loadOrderPort;
    }

    @Override
    public OrderView getOrder(UUID orderId) {
        return loadOrderPort.loadOrder(orderId)
                .map(OrderView::from)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    @Override
    public List<OrderView> getOrders() {
        return loadOrderPort.loadOrders().stream()
                .sorted(Comparator.comparing(Order::placedAt).reversed())
                .map(OrderView::from)
                .toList();
    }
}
