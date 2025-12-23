package com.example.first_project.model;

import java.time.LocalDateTime;
import com.example.first_project.model.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "camera_id")
    private Camera camera;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address address;

    private Integer quantity;

    private LocalDateTime orderAt;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    public Order() {
        this.quantity = 1;
        this.orderAt = LocalDateTime.now();
        this.status = OrderStatus.PENDING;
    }
}
