package com.example.onion.application.order.cancel;

import com.example.onion.application.order.model.OrderView;
import com.example.onion.application.order.port.out.LoadOrderPort;
import com.example.onion.application.order.port.out.SaveOrderPort;
import com.example.onion.domain.exception.OrderNotFoundException;
import com.example.onion.domain.model.Order;

import java.util.UUID;

public class CancelOrderService implements CancelOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final SaveOrderPort saveOrderPort;

    public CancelOrderService(LoadOrderPort loadOrderPort, SaveOrderPort saveOrderPort) {
        this.loadOrderPort = loadOrderPort;
        this.saveOrderPort = saveOrderPort;
    }

    @Override
    public OrderView cancelOrder(UUID orderId) {
        Order order = loadOrderPort.loadOrder(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        return OrderView.from(saveOrderPort.saveOrder(order.cancel()));
    }
}
