package anudeepreddy.example.ChatApplicationUserService.Controller;

import anudeepreddy.example.ChatApplicationUserService.DTO.ChangeUsernameDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.ForgotPasswordDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.LoginDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.UpdatePasswordDTO;
import anudeepreddy.example.ChatApplicationUserService.Model.UserModel;
import anudeepreddy.example.ChatApplicationUserService.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import javax.swing.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/ChatApplication/User")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser( @Valid @RequestBody UserModel userModel){
        return ResponseEntity.ok(userService.registerUser(userModel));
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@Valid @RequestBody LoginDTO loginDTO){
        return ResponseEntity.ok(userService.loginUser(loginDTO));
    }

    @PatchMapping("/updatePassword")
    public ResponseEntity<String> updatePassword(Authentication authentication,@Valid @RequestBody UpdatePasswordDTO updatePasswordDTO){
        String username=authentication.getName();
        return ResponseEntity.ok(userService.updatePassword(username,updatePasswordDTO));
    }

    @PatchMapping("/changeUsernmae")
    public ResponseEntity<String> changeUsername(Authentication authentication, @Valid @RequestBody ChangeUsernameDTO changeUsernameDTO){
        String username=authentication.getName();
        return ResponseEntity.ok(userService.changeUsername(username,changeUsernameDTO));
    }

    @PatchMapping("/forgotPassword")
    public ResponseEntity<String> forgetPassword( @Valid @RequestBody ForgotPasswordDTO forgotPasswordDTO){
        return ResponseEntity.ok(userService.forgotPassword(forgotPasswordDTO));
    }

    @DeleteMapping("/deleteUser")
    public ResponseEntity<String> deleteUser(Authentication authentication){
        String username=authentication.getName();
        return ResponseEntity.ok(userService.deleteUser(username));
    }

    @GetMapping("/requestForOTP")
    public ResponseEntity<String> requestForOTP(Authentication authentication){
        String username=authentication.getName();
        return ResponseEntity.ok(userService.generateOTP(username));
    }




}
