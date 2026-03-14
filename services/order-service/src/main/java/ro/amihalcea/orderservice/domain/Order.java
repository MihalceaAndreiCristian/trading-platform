package ro.amihalcea.orderservice.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "orders")
@Data
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String symbol;

    private int quantity;

    @Enumerated(EnumType.STRING)
    private OrderSide side;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Instant createdAt;

    public Order() {}

    @PrePersist
    void prePersist() {
        createdAt = Instant.now();
        status = OrderStatus.NEW;
    }


}