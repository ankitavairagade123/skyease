package com.skyease.backend.dto;

import com.skyease.backend.model.Flight;
import lombok.*;

import java.time.LocalDateTime;

public class BookingRequest {

        private Long flightId;
        private String seatNumber;

        private String passengerName;
        private String passengerEmail;
        private String passengerPhone;

    public Long getFlightId() {
        return flightId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getPassengerEmail() {
        return passengerEmail;
    }

    public String getPassengerPhone() {
        return passengerPhone;
    }

    // ✅ SETTERS

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public void setPassengerEmail(String passengerEmail) {
        this.passengerEmail = passengerEmail;
    }

    public void setPassengerPhone(String passengerPhone) {
        this.passengerPhone = passengerPhone;
    }
}


