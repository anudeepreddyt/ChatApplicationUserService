package anudeepreddy.example.ChatApplicationUserService.Exception;

public class UserMailAlreadyExistException extends RuntimeException {
    public UserMailAlreadyExistException(String message) {
        super(message);
    }
}
