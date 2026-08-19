package anudeepreddy.example.ChatApplicationUserService.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;

    @NotBlank(message = "username should not be blank")
    @Pattern(regexp = "^[a-z0-9_]+$",message = "username should only small letters")
    private String username;
    @Size(min = 5,message = "Size of password should be min 5")
    @NotBlank(message = "password should not be blank")
    private String password;
    @Email(message = "enter valid email id!!!!")
    @NotBlank(message = "mail id should not be blank")
    private String usermail;
    private String userid;
    private String purpose;
    private LocalDateTime creationTime;
    private LocalDateTime detailsUpdatedTime;
    private String otp;
    private LocalDateTime otpCreation;
    private LocalDateTime otpExpiration;
}
