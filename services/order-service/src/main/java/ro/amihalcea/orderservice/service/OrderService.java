package ro.amihalcea.orderservice.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ro.amihalcea.orderservice.api.CreateOrderRequest;
import ro.amihalcea.orderservice.domain.Order;
import ro.amihalcea.orderservice.repository.OrderRepository;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Transactional
    public Order createOrder(CreateOrderRequest request) {

        Order order = new Order();
        order.setSymbol(request.symbol());
        order.setQuantity(request.quantity());
        order.setSide(request.side());

        Order saved = orderRepository.save(order);

        kafkaTemplate.send("orders", saved.getId().toString());

        return saved;
    }
}