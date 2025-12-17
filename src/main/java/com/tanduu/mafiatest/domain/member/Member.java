package com.tanduu.mafiatest.domain.member;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // DB PK (1, 2, 3...)

    @Column(unique = true, nullable = false)
    private String username; // 로그인 아이디 (user1)

    private String nickname; // 게임에서 쓸 닉네임 (지존마피아)

    // private String password; // (보안을 위해 나중에 추가)
}
