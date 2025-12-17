package com.tanduu.mafiatest.domain.game.role.impl;

import com.tanduu.mafiatest.domain.game.model.GameRoom;
import com.tanduu.mafiatest.domain.game.model.RoleType;
import com.tanduu.mafiatest.domain.game.role.RoleHandler;
import org.springframework.stereotype.Component;

@Component
public class DoctorHandler implements RoleHandler {

    @Override
    public RoleType getRoleType() {
        return RoleType.DOCTOR;
    }

    @Override
    public void executeNightAbility(GameRoom room, String userId, String targetId) {
        // 의사는 투표함에 "SAVE:targetId" 형태로 저장
        room.getVotes().put(userId, "SAVE:" + targetId);
    }
}
