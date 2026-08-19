package anudeepreddy.example.ChatApplicationUserService.Service;

import anudeepreddy.example.ChatApplicationUserService.Model.UserModel;
import anudeepreddy.example.ChatApplicationUserService.Model.UserPrincipal;
import anudeepreddy.example.ChatApplicationUserService.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel userModel=userRepo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Username not found try again crt one"));
        return new UserPrincipal(userModel);
    }
}
