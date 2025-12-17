package com.tanduu.mafiatest.domain.game.role;

import com.tanduu.mafiatest.domain.game.model.GameRoom;
import com.tanduu.mafiatest.domain.game.model.RoleType;

public interface RoleHandler {
    // 이 핸들러가 담당하는 직업
    RoleType getRoleType();

    // 밤에 능력을 썼을 때 실행될 로직
    // targetId: 마피아에겐 죽일 사람, 의사에겐 살릴 사람
    void executeNightAbility(GameRoom room, String userId, String targetId);
}
