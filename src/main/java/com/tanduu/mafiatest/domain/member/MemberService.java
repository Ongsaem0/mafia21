package com.tanduu.mafiatest.domain.member;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    // 회원가입 (간단 버전)
    @Transactional
    public Member signup(String username, String nickname) {
        if (memberRepository.existsByNickname(nickname)) {
            throw new IllegalArgumentException("이미 존재하는 닉네임입니다.");
        }

        Member newMember = Member.builder()
                .username(username)
                .nickname(nickname)
                .build();

        return memberRepository.save(newMember);
    }
}
