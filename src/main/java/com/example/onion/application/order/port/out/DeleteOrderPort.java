package com.example.onion.application.order.port.out;

import java.util.UUID;

public interface DeleteOrderPort {

    void deleteOrder(UUID orderId);
}
