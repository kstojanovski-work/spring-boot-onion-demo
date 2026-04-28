package com.example.onion.config;

import com.example.onion.application.order.port.out.LoadOrderPort;
import com.example.onion.application.order.port.out.OrderNumberGeneratorPort;
import com.example.onion.application.order.port.out.ProductCatalogPort;
import com.example.onion.application.order.port.out.SaveOrderPort;
import com.example.onion.application.order.cancel.CancelOrderService;
import com.example.onion.application.order.delete.DeleteOrderService;
import com.example.onion.application.order.get.GetOrderService;
import com.example.onion.application.order.place.PlaceOrderService;
import com.example.onion.application.order.port.out.DeleteOrderPort;
import com.example.onion.application.product.get.GetProductService;
import com.example.onion.application.product.port.out.LoadProductPort;
import com.example.onion.infrastructure.persistence.order.OrderJpaMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class ApplicationConfig {

    @Bean
    OrderJpaMapper orderJpaMapper() {
        return new OrderJpaMapper();
    }

    @Bean
    PlaceOrderService placeOrderService(
            ProductCatalogPort productCatalogPort,
            SaveOrderPort saveOrderPort,
            OrderNumberGeneratorPort orderNumberGeneratorPort,
            Clock clock
    ) {
        return new PlaceOrderService(productCatalogPort, saveOrderPort, orderNumberGeneratorPort, clock);
    }

    @Bean
    GetOrderService getOrderService(LoadOrderPort loadOrderPort) {
        return new GetOrderService(loadOrderPort);
    }

    @Bean
    GetProductService getProductService(LoadProductPort loadProductPort) {
        return new GetProductService(loadProductPort);
    }

    @Bean
    CancelOrderService cancelOrderService(LoadOrderPort loadOrderPort, SaveOrderPort saveOrderPort) {
        return new CancelOrderService(loadOrderPort, saveOrderPort);
    }

    @Bean
    DeleteOrderService deleteOrderService(LoadOrderPort loadOrderPort, DeleteOrderPort deleteOrderPort) {
        return new DeleteOrderService(loadOrderPort, deleteOrderPort);
    }

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}
