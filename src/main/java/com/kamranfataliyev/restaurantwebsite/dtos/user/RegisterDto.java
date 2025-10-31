package com.kamranfataliyev.restaurantwebsite.dtos.user;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDto {
    @NotNull
    @Pattern(regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$",message = "Email formati duzgun deyil")
    private String email;
    @NotNull
    @Size(min = 3, max = 30, message = "Ad minimum 3 maksimum 30 simvoldan ibaret olmalidir.")
    private String firstName;
    @NotNull
    @Size(min = 3, max = 30, message = "Soyad minimum 3 maksimum 30 simvoldan ibaret olmalidir.")
    private String lastName;
    @NotNull
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$", message = "Sifre en az 8 simvol olmalı, bir böyük hərf, bir kiçik hərf, bir rəqəm və bir xüsusi simvol daxil etməlisiniz.")
    private String password;
}
