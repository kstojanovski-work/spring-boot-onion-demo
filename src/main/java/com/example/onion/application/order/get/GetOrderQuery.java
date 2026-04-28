package com.example.onion.application.order.get;

import com.example.onion.application.order.model.OrderView;

import java.util.List;
import java.util.UUID;

public interface GetOrderQuery {

    OrderView getOrder(UUID orderId);

    List<OrderView> getOrders();
}
