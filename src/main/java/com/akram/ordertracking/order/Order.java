package com.akram.ordertracking.order;

import com.akram.ordertracking.agent.DeliveryAgent;
import com.akram.ordertracking.common.Enums.Status;
import com.akram.ordertracking.restaurant.Restaurant;
import com.akram.ordertracking.user.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private int id;
    private double bill;
    @Enumerated(EnumType.STRING)
    private Status status;
    @Column(name = "order_date_time")
    private LocalDateTime orderDateTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Users customer;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private DeliveryAgent agent;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;
}
