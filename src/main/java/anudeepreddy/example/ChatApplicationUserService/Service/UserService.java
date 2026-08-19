package anudeepreddy.example.ChatApplicationUserService.Service;

import anudeepreddy.example.ChatApplicationUserService.DTO.ChangeUsernameDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.ForgotPasswordDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.LoginDTO;
import anudeepreddy.example.ChatApplicationUserService.DTO.UpdatePasswordDTO;
import anudeepreddy.example.ChatApplicationUserService.Exception.*;
import anudeepreddy.example.ChatApplicationUserService.Model.UserModel;
import anudeepreddy.example.ChatApplicationUserService.Repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTService jwtService;

    public String generateOTP(String username){
        SecureRandom random=new SecureRandom();
        UserModel userModel=userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found!!!!"));
        userModel.setOtp(String.valueOf(100000+random.nextInt(900000)));
        userModel.setOtpCreation(LocalDateTime.now());
        userModel.setOtpExpiration(LocalDateTime.now().plusMinutes(5));
        userRepo.save(userModel);
        return "OTP generated valid for 5 mins";
    }

    public String registerUser(UserModel userModel) {
        if(userRepo.existsByUsername(userModel.getUsername())){
            throw new UsernameAlreadyExist("Username already exist try new one");
        }
        if(userRepo.existsByUsermail(userModel.getUsermail())){
            throw new UserMailAlreadyExistException("Usermail already exist try new one");
        }
        userModel.setCreationTime(LocalDateTime.now());
        userModel.setDetailsUpdatedTime(LocalDateTime.now());
        userModel.setUserid(UUID.randomUUID().toString().substring(0,14));
        userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
        userRepo.save(userModel);
        return "User Added Successfully";
    }



    public String loginUser(@Valid LoginDTO loginDTO) {
        Authentication authentication=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDTO.getUsername(),loginDTO.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtService.generateToken(loginDTO.getUsername());
        }
        return "Invalid User";
    }

    public String updatePassword(String username,  UpdatePasswordDTO updatePasswordDTO) {
        UserModel userModel=userRepo.findByUsername(updatePasswordDTO.getUsername()).orElseThrow(()->new UsernameNotFoundException("Username not found!!!!"));
        if(!username.equals(updatePasswordDTO.getUsername())){
            throw new UsernameMismatchException("Username not matched!!!!");
        }
        if(!passwordEncoder.matches(updatePasswordDTO.getOldPassword(),userModel.getPassword())){
            throw new PasswordMismatchException("Old Password not matched try again!!!");
        }
        if(passwordEncoder.matches(updatePasswordDTO.getNewPassword(),userModel.getPassword())){
            throw new PasswordMismatchException("Old password and new password shouldn't be same!!!!");
        }
        if(updatePasswordDTO.getOldPassword().equals(updatePasswordDTO.getNewPassword())){
            throw new PasswordMismatchException("new password and old password shouldn't be same");
        }

        userModel.setPassword(passwordEncoder.encode(updatePasswordDTO.getNewPassword()));
        userRepo.save(userModel);
        return "Password Updated Successfully";
    }

    public String changeUsername(String username,  ChangeUsernameDTO changeUsernameDTO) {
        UserModel userModel=userRepo.findByUsername(username).orElseThrow(()-> new UsernameNotFoundException("Username not found!!!"));
        if(changeUsernameDTO.getNewUsername().equals(userModel.getUsername())){
            throw new UsernameAlreadyExist("Old username and new Username should not match!!!!");
        }
        if(changeUsernameDTO.getOldUsername().equals(changeUsernameDTO.getNewUsername())){
            throw new UsernameAlreadyExist("Old username and new username should not match!!!!");
        }
        userModel.setUsername(changeUsernameDTO.getNewUsername());
        userRepo.save(userModel);
        return "Usernama changed Successfully...";
    }

    public String forgotPassword( ForgotPasswordDTO forgotPasswordDTO) {
        UserModel userModel=userRepo.findByUsername(forgotPasswordDTO.getUsername()).orElseThrow(()->new UsernameNotFoundException("Username not found!!!"));
        if(!userModel.getOtp().equals(forgotPasswordDTO.getOtp())){
            throw new InvalidOTPException("OTP not matched!!!!");
        }
        if(userModel.getOtpExpiration().isBefore(LocalDateTime.now())){
            throw new OTPExpiredException("OTP expired try again...");

        }
        userModel.setPassword(passwordEncoder.encode(forgotPasswordDTO.getNewPassword()));
        userRepo.save(userModel);
        return "Password Changed Successfully...";
    }

    public String deleteUser(String username) {
        UserModel userModel=userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Username not found!!!!"));
        userRepo.delete(userModel);
        return "User deleted Successfully...";
    }

}
