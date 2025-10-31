package com.kamranfataliyev.restaurantwebsite.models;

import com.kamranfataliyev.restaurantwebsite.enums.PersonCount;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phoneNumber;
    private String email;
    @Enumerated(EnumType.STRING)
    private PersonCount personCount;
    private LocalDateTime dateTime;
}
