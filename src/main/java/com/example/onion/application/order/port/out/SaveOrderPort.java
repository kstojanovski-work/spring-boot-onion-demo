package com.example.onion.application.order.port.out;

import com.example.onion.domain.model.Order;

public interface SaveOrderPort {

    Order saveOrder(Order order);
}
