package com.salonTop.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "salon_services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SalonService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;     // Example: "Haircut", "Facial"
    private Double price;
}
