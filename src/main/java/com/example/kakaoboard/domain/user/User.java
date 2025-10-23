package com.example.kakaoboard.domain.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String kakaoId;   // 카카오 ID

    @Column(unique = true)
    private String email;

    private String nickname;

    private String profileImage;  // 프로필 이미지 URL
}
