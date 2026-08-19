package anudeepreddy.example.ChatApplicationUserService.Repo;


import anudeepreddy.example.ChatApplicationUserService.Model.UserModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<UserModel,Integer> {


    boolean existsByUsermail(String usermail);

    boolean existsByUsername(String username);

    Optional<UserModel> findByUsername(String username);
}
