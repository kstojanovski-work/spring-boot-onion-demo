package com.example.onion.application.order.place;

import com.example.onion.application.order.model.OrderView;

public interface PlaceOrderUseCase {

    OrderView placeOrder(PlaceOrderCommand command);
}
