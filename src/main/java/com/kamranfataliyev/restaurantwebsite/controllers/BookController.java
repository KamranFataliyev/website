package com.kamranfataliyev.restaurantwebsite.controllers;

import com.kamranfataliyev.restaurantwebsite.dtos.booking.BookingSentDto;
import com.kamranfataliyev.restaurantwebsite.models.Booking;
import com.kamranfataliyev.restaurantwebsite.services.BookingService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookController {

    private final BookingService bookingService;

    public BookController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/booking")
    public String book(Model model,String success){
        model.addAttribute("bookingSentDto", new BookingSentDto());
        if(success!=null){
            model.addAttribute("success",true);
        }else{
            model.addAttribute("success",false);
        }
        return "book";
    }


    @PostMapping("/booking")
    public String contact(@Valid BookingSentDto bookingSentDto, BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return "book.html";
        }
        bookingService.sendEmail(bookingSentDto);
        return "redirect:/booking?success=true";
    }
}
