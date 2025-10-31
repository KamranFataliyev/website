package com.kamranfataliyev.restaurantwebsite.repositories;

import com.kamranfataliyev.restaurantwebsite.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface    BookingRepository extends JpaRepository<Booking,Long> {
}
