package com.tanduu.mafiatest.domain.game.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@Setter
@Builder
public class GameRoom implements Serializable {
    private String roomId;
    private GamePhase phase; // DAY, NIGHT, VOTE
    private int dayNumber; // 1일차, 2일차...
    private long timerEndTime; // 현재 단계가 끝나는 시간 (Timestamp)

    // 참가자 목록 (ID -> Player)
    @Builder.Default
    private Map<String, Player> players = new ConcurrentHashMap<>();

    // 투표함 (누가 -> 누구를)
    @Builder.Default
    private Map<String, String> votes = new ConcurrentHashMap<>();

    // 사망자 목록 (순서대로 기록)
    @Builder.Default
    private List<String> deadPlayers = new ArrayList<>();
}
