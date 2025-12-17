package com.tanduu.mafiatest.infra.jpa;

import com.tanduu.mafiatest.domain.member.Member;
import com.tanduu.mafiatest.domain.member.MemberRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// JpaRepository<Entity, ID타입>을 상속받으면 자동으로 구현체가 생성됨
@Repository
public interface MemberJpaRepository extends JpaRepository<Member, Long>, MemberRepository {

    // MemberRepository(Domain)에 있는 메서드 이름과 똑같이 만들면 자동 연결됨
    Optional<Member> findByUsername(String username);
    boolean existsByNickname(String nickname);
}
