package com.example.bookstrore.service;

import com.example.bookstrore.entity.User;
import com.example.bookstrore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private EmailService emailService;

    public String forgotPassword(String email) {

        Optional<User> optionalUser = repository.findByEmail(email);

        if(optionalUser.isEmpty()) {
            return "Email not found";
        }

        User user = optionalUser.get();

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        user.setOtp(otp);

        repository.save(user);

        emailService.sendOtpEmail(email, otp);

        return "OTP sent to email";
    }
}
