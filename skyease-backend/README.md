✈️ SkyEase – Airline Booking Backend System
📌 Project Overview

SkyEase is a RESTful airline booking backend built using Spring Boot and MySQL.
It allows users to search flights, view available seats, book tickets, update bookings, and cancel reservations.

🛠 Tech Stack

Java 17+

Spring Boot

Spring Data JPA

MySQL

Hibernate

REST APIs

Lombok

🚀 Features

Create and manage flights

Automatic seat generation for each flight

Search flights by source, destination, and date

View available seats

Book a seat with passenger details

Prevent duplicate seat booking

Update booked seat

Cancel booking

Proper HTTP status handling

📂 Database Design

Entities:

Flight

Seat

Booking

Relationships:

One Flight → Many Seats

One Flight → Many Bookings

Seat linked to Flight

Booking linked to Flight

📡 API Endpoints
Flights

GET /api/flights/all

GET /api/flights/search

POST /api/flights

Bookings

POST /api/bookings/{flightId}

GET /api/bookings/all

GET /api/bookings/passenger/{name}

PUT /api/bookings/{id}

DELETE /api/bookings/{id}

🧪 Sample Booking Request
POST /api/bookings/1?passengerName=Ankita&seatNumber=A1

🎯 Future Improvements

Add authentication (JWT)

Add payment simulation

Add Swagger documentation

Deploy to cloud