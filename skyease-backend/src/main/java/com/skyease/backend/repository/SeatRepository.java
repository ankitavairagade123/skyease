package com.skyease.backend.repository;

import com.skyease.backend.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByFlightIdAndBookedFalse(Long flightId);



    Optional<Seat> findByFlightIdAndSeatNumber(Long flightId, String seatNumber);
}

