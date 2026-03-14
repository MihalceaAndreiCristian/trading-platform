package ro.amihalcea.orderservice.api;

import ro.amihalcea.orderservice.domain.OrderSide;

public record CreateOrderRequest(
        String symbol,
        int quantity,
        OrderSide side
) {}