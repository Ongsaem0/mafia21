package com.tanduu.mafiatest.domain.game.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class Player implements Serializable {
    private String id;        // 유저 ID
    private String nickname;  // 닉네임
    private RoleType role;    // MAFIA, DOCTOR, CITIZEN
    private boolean isAlive;  // 생존 여부
}
