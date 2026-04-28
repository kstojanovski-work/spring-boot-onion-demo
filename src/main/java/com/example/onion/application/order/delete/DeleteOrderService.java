package com.example.onion.application.order.delete;

import com.example.onion.application.order.port.out.DeleteOrderPort;
import com.example.onion.application.order.port.out.LoadOrderPort;
import com.example.onion.domain.exception.OrderNotFoundException;

import java.util.UUID;

public class DeleteOrderService implements DeleteOrderUseCase {

    private final LoadOrderPort loadOrderPort;
    private final DeleteOrderPort deleteOrderPort;

    public DeleteOrderService(LoadOrderPort loadOrderPort, DeleteOrderPort deleteOrderPort) {
        this.loadOrderPort = loadOrderPort;
        this.deleteOrderPort = deleteOrderPort;
    }

    @Override
    public void deleteOrder(UUID orderId) {
        if (loadOrderPort.loadOrder(orderId).isEmpty()) {
            throw new OrderNotFoundException(orderId);
        }

        deleteOrderPort.deleteOrder(orderId);
    }
}
