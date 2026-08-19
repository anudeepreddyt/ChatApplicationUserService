package anudeepreddy.example.ChatApplicationUserService.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChangeUsernameDTO {

    @NotBlank(message = "username should not be blank")
    @Pattern(regexp = "^[a-z0-9_]+$",message = "username should only small letters")
    private String oldUsername;
    @NotBlank(message = "username should not be blank")
    @Pattern(regexp = "^[a-z0-9_]+$",message = "username should only small letters")
    private String newUsername;
}
