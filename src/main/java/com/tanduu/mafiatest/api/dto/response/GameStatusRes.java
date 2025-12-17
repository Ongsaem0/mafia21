package com.tanduu.mafiatest.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import java.util.List;

@Getter
@Builder
@AllArgsConstructor
public class GameStatusRes {
    private String phase;       // 현재 단계 (DAY, NIGHT, VOTE)
    private long remainingTime; // 남은 시간 (초)
    private List<PlayerRes> survivors; // 생존자 목록
    private String systemMessage; // "밤이 되었습니다." 같은 알림
}
