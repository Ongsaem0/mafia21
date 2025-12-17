package com.tanduu.mafiatest.global.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Component
public class GameTimer {

    // 동시에 여러 방의 타이머를 돌려야 하므로 스레드 풀 10개 생성
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

    /**
     * 특정 시간(seconds) 후에 task를 실행합니다.
     * 예: 30초 뒤에 밤 투표 종료
     */
    public void startTimer(long seconds, Runnable task) {
        scheduler.schedule(task, seconds, TimeUnit.SECONDS);
    }
}
