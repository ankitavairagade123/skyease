package com.skyease.backend.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.*;

@Entity
@Table(name = "flights")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String source;
    private String destination;

    private LocalDate date;


    private LocalTime departureTime;

    private double price;

//    public Flight(Long id, String source, String destination,
//                  LocalDate date, LocalTime departureTime, double price) {
//        this.id = id;
//        this.source = source;
//        this.destination = destination;
//        this.date = date;
//        this.departureTime = departureTime;
//        this.price = price;
//    }

}
