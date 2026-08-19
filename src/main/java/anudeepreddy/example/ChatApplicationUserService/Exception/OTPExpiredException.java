package anudeepreddy.example.ChatApplicationUserService.Exception;

public class OTPExpiredException extends RuntimeException {
    public OTPExpiredException(String message) {
        super(message);
    }
}
