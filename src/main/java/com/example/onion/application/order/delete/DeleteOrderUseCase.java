package com.example.onion.application.order.delete;

import java.util.UUID;

public interface DeleteOrderUseCase {

    void deleteOrder(UUID orderId);
}
