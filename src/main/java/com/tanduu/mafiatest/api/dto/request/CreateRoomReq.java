package com.tanduu.mafiatest.api.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CreateRoomReq {
    private String title;       // 방 제목
    private int maxPlayers;     // 최대 인원 (예: 8명)
    private String hostId;      // 방장 ID (나중에 토큰에서 꺼낼 수도 있음)
}
