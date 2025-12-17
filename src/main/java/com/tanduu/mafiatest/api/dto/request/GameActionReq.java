package com.tanduu.mafiatest.api.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class GameActionReq {
    private String roomId;
    private String userId;      // 행동하는 사람
    private String targetId;    // 대상 (투표 대상, 살해 대상)
    private String actionType;  // "VOTE", "KILL", "HEAL"
}
