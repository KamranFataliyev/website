package com.kamranfataliyev.restaurantwebsite.services;

import com.kamranfataliyev.restaurantwebsite.dtos.booking.BookingSentDto;
import com.kamranfataliyev.restaurantwebsite.models.Booking;
import jakarta.validation.Valid;

import java.util.List;

public interface BookingService {

    List<BookingSentDto> getAdminBooks();

    void sendEmail(@Valid BookingSentDto bookingSentDto);

    BookingSentDto getViewBooks(Long id);

    void removeBook(Long id);
}
