package com.tanduu.mafiatest.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class RoomRes {
    private String roomId;      // 방 고유 ID
    private String title;       // 방 제목
    private int currentPlayers; // 현재 인원
    private int maxPlayers;     // 최대 인원
    private String status;      // WAITING, PLAYING
}
