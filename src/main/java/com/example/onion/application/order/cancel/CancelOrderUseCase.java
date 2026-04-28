package com.example.onion.application.order.cancel;

import com.example.onion.application.order.model.OrderView;

import java.util.UUID;

public interface CancelOrderUseCase {

    OrderView cancelOrder(UUID orderId);
}
