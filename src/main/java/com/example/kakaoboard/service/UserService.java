package com.example.kakaoboard.service;

import com.example.kakaoboard.domain.user.User;
import com.example.kakaoboard.domain.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public Optional<User> findByKakaoId(String kakaoId) {
        return userRepository.findByKakaoId(kakaoId);
    }

    public User save(User user) {
        return userRepository.save(user);
    }
}
