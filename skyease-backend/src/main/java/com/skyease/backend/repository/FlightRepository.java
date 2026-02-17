package com.skyease.backend.repository;

import com.skyease.backend.model.Booking;
import com.skyease.backend.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {

        List<Flight> findBySourceAndDestinationAndDepartureTimeBetween(
                String source,
                String destination,
                LocalDateTime start,
                LocalDateTime end
        );

    List<Flight> findBySourceAndDestinationAndDate(String trim, String trim1, LocalDate date);

}
