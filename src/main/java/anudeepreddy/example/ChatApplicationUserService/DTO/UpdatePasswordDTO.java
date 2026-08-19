package anudeepreddy.example.ChatApplicationUserService.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePasswordDTO {

    @NotBlank(message = "username should not be blank")
    @Pattern(regexp = "^[a-z0-9_]+$",message = "username should only small letters")
    private String username;
    @Size(min = 5,message = "Size of password should be min 5")
    @NotBlank(message = "password should not be blank")
    private String oldPassword;
    @Size(min = 5,message = "Size of password should be min 5")
    @NotBlank(message = "password should not be blank")
    private String newPassword;

}
