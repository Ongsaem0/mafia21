package com.tanduu.mafiatest.domain.game.model;

public enum GamePhase {
    WAITING,    // 대기 중
    DAY,        // 낮 (자유 토론)
    VOTE,       // 투표 시간
    NIGHT,      // 밤 (마피아 살인, 의사 치료)
    END         // 게임 종료
}
