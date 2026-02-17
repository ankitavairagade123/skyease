package com.skyease.backend.repository;

import com.skyease.backend.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByPassengerName(String passengerName);

    boolean existsByFlightIdAndSeatNumber(Long flightId, String seatNumber);

    List<Booking> findByFlightId(Long flightId);


}
