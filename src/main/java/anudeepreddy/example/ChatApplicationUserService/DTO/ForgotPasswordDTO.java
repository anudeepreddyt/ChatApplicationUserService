package anudeepreddy.example.ChatApplicationUserService.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ForgotPasswordDTO {

    @NotBlank(message = "username should not be blank")
    @Pattern(regexp = "^[a-z0-9_]+$",message = "username should only small letters")
    private String username;
    private String otp;
    @Size(min = 5,message = "Size of password should be min 5")
    @NotBlank(message = "password should not be blank")
    private String newPassword;
}
