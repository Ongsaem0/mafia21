package com.tanduu.mafiatest.domain.game.role.impl;

import com.tanduu.mafiatest.domain.game.model.GameRoom;
import com.tanduu.mafiatest.domain.game.model.RoleType;
import com.tanduu.mafiatest.domain.game.role.RoleHandler;
import org.springframework.stereotype.Component;

@Component
public class MafiaHandler implements RoleHandler {

    @Override
    public RoleType getRoleType() {
        return RoleType.MAFIA;
    }

    @Override
    public void executeNightAbility(GameRoom room, String userId, String targetId) {
        // 마피아는 투표함에 "KILL:targetId" 형태로 저장해둠
        // (실제 처리는 밤이 끝날 때 집계해서 처리)
        room.getVotes().put(userId, "KILL:" + targetId);
    }
}
