package com.tanduu.mafiatest.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class PlayerRes {
    private String userId;
    private String nickname;
    private boolean isAlive;
    // role 필드는 본인 외에는 절대 보내면 안 됨! (따로 처리)
}
