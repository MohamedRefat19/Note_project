package com.NoteProject.NoteProject.Service;

import com.NoteProject.NoteProject.Model.User;
import com.NoteProject.NoteProject.Repository.UserRepo;
import com.NoteProject.NoteProject.Requests.LoginRequest;
import com.NoteProject.NoteProject.Requests.RegisterRequest;
import com.NoteProject.NoteProject.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public User FindUserBYUsernamae(String username){
        Optional<User>user = userRepo.findByUsername(username);
        return user.orElseThrow(()-> new RuntimeException("User is not found with username:"+username));
    }
    public String RegisterUser(RegisterRequest request){
        validateRegisterRequest(request);
        User user =new User();
        user.setUsername(request.getUsername());
        user.setName(request.getName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepo.save(user);
        return"User registered successfully" ;
    }
    public String loginUser(LoginRequest request) {

        User user = userRepo.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        return jwtUtil.generateToken(user.getUsername());
    }
    public void  DeleteUser(String username){
        User user = FindUserBYUsernamae(username);
        userRepo.delete(user);
    }
    public User updateUser(String username, User updatedUser) {
        User existingUser = FindUserBYUsernamae(username);
        if (updatedUser.getName() != null) {
            existingUser.setName(updatedUser.getName());
        }
        if (updatedUser.getPassword() != null) {
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        }
        return userRepo.save(existingUser);
    }


    private void validateRegisterRequest(RegisterRequest request) {
        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username is already taken");
        }
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username cannot be empty");
        }
        if (request.getUsername().length() < 3 || request.getUsername().length() > 20) {
            throw new RuntimeException("Username must be between 3 and 20 characters");
        }
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new RuntimeException("Password cannot be empty");
        }
        if (!request.getPassword().matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$")) {
            throw new RuntimeException("Password must be at least 8 characters long and include a mix of upper/lowercase letters, numbers, and special characters");
        }
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new RuntimeException("Name cannot be empty");
        }

    }
}
