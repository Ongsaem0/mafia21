package com.tanduu.mafiatest.api.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class JoinRoomReq {
    private String roomId;      // 입장할 방 번호
    private String nickname;    // 사용할 닉네임
}
