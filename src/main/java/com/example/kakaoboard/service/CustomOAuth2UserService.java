package com.example.kakaoboard.service;

import com.example.kakaoboard.domain.user.User;
import com.example.kakaoboard.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserService userService;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) {
        OAuth2User oAuth2User = super.loadUser(userRequest);

        Map<String, Object> attributes = oAuth2User.getAttributes();

        // Kakao 사용자 정보 가져오기
        Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
        Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");

        String kakaoId = String.valueOf(attributes.get("id"));
        String nickname = (String) profile.get("nickname");  // profile_nickname
        String email = (String) kakaoAccount.get("email");   // account_email
        String profileImage = (String) profile.get("profile_image"); // profile_image

        // DB에 이미 있는지 확인
        User user = userService.findByKakaoId(kakaoId)
                .orElseGet(() -> {
                    // 없으면 새로 생성
                    User newUser = User.builder()
                            .kakaoId(kakaoId)
                            .nickname(nickname)
                            .email(email)
                            .profileImage(profileImage)
                            .build();
                    return userService.save(newUser);
                });

        return oAuth2User;
    }
}
