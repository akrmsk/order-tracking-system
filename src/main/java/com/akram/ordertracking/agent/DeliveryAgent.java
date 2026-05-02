package com.akram.ordertracking.agent;

import com.akram.ordertracking.user.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "delivery_agents")
public class DeliveryAgent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "vehicle_name")
    private String vehicleName;
    @Column(name = "vehicle_number")
    private String vehicleNumber;
    private boolean available;

    @OneToOne
    @JoinColumn(name = "user_id")
    private Users user;

}
