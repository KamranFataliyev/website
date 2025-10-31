package com.kamranfataliyev.restaurantwebsite.services.impls;
import com.kamranfataliyev.restaurantwebsite.dtos.booking.BookingSentDto;
import com.kamranfataliyev.restaurantwebsite.models.Booking;
import com.kamranfataliyev.restaurantwebsite.repositories.BookingRepository;
import com.kamranfataliyev.restaurantwebsite.services.BookingService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ModelMapper modelMapper;

    public BookingServiceImpl(BookingRepository bookingRepository, ModelMapper modelMapper) {
        this.bookingRepository = bookingRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public void sendEmail(BookingSentDto bookingSentDto) {
        Booking booking = new Booking();
        booking.setEmail(bookingSentDto.getEmail());
        booking.setName(bookingSentDto.getName());
        booking.setDateTime(bookingSentDto.getDateTime());
        booking.setPhoneNumber(bookingSentDto.getPhoneNumber());
        booking.setPersonCount(bookingSentDto.getPersonCount());
        bookingRepository.save(booking);
    }

    @Override
    public BookingSentDto getViewBooks(Long id) {
        Booking findBooks = bookingRepository.findById(id).orElseThrow();
        BookingSentDto bookingSentDto = new BookingSentDto(findBooks.getId(),findBooks.getName(),findBooks.getEmail(),findBooks.getPhoneNumber(),findBooks.getDateTime(),findBooks.getPersonCount());
        return bookingSentDto;
    }

    @Override
    public void removeBook(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        bookingRepository.delete(booking);
    }

    @Override
    public List<BookingSentDto> getAdminBooks() {
        List<Booking> findBooks = bookingRepository.findAll();
        List<BookingSentDto> books = findBooks.stream().map(booking -> modelMapper.map(booking,BookingSentDto.class)).collect(Collectors.toList());
        return books;
    }


}
