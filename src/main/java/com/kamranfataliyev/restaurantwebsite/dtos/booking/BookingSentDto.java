package com.kamranfataliyev.restaurantwebsite.dtos.booking;

import com.kamranfataliyev.restaurantwebsite.enums.PersonCount;
import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;


import java.time.LocalDateTime;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingSentDto {
    private Long id;
    @NotNull
    @Size(min = 3, max = 30, message = "Ad minimum 3 maksimum 30 simvoldan ibaret olmalidir.")
    private String name;
    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$",message = "Email formati duzgun deyil")
    private String email;
    @NotBlank(message = "Phone number cannot be empty")
    @Pattern(
            regexp = "^(\\+994|0)(50|51|55|70|77)\\d{7}$",
            message = "Invalid phone number format. Example: +994501234567 or 0501234567"
    )
    private String phoneNumber;
    @NotNull
    @Future(message = "Reservation date must be in the future!")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime dateTime;
    private PersonCount personCount;

}
