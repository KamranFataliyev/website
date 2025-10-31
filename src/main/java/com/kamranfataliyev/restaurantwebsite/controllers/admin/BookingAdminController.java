package com.kamranfataliyev.restaurantwebsite.controllers.admin;

import com.kamranfataliyev.restaurantwebsite.dtos.booking.BookingSentDto;
import com.kamranfataliyev.restaurantwebsite.services.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookingAdminController {

    private final BookingService bookingService;

    public BookingAdminController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/admin/booking")
    public String index(Model model){
        List<BookingSentDto> bookingSentDtos = bookingService.getAdminBooks();
        model.addAttribute("books", bookingSentDtos);
        return "admin/booking/index";
    }

    @GetMapping("/admin/booking/view/{id}")
    public String view(@PathVariable Long id , Model model){
        BookingSentDto bookingSentDto = bookingService.getViewBooks(id);
        model.addAttribute("booking", bookingSentDto);
        return "/admin/booking/view";
    }

    @GetMapping("/admin/booking/remove/{id}")
    public String remove(@PathVariable Long id){
        return "/admin/booking/remove";
    }

    @PostMapping("/admin/booking/remove/{id}")
    public String delete(@PathVariable Long id){
        bookingService.removeBook(id);
        return "redirect:/admin/booking";
    }




}
