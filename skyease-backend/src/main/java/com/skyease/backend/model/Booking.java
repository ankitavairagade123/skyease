package com.skyease.backend.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String passengerName;

    private LocalDateTime bookingTime;

    private String seatNumber;

    private String passengerEmail;

    private String passengerPhone;

    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;


}
