package com.tanduu.mafiatest.infra.redis;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tanduu.mafiatest.domain.game.model.GameRoom;
//import com.tanduu.mafiatest.infra.redis.repository.GameRoomRepository; // 도메인에 인터페이스가 있다면 import
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
@RequiredArgsConstructor
public class GameRoomRedisRepository { // implements GameRoomRepository (도메인 인터페이스 구현 권장)

    private final RedisTemplate<String, Object> redisTemplate;
    private final ObjectMapper objectMapper; // JSON 변환기

    private static final String KEY_PREFIX = "GAME_ROOM:";

    // 방 저장 (TTL: 1시간 뒤 자동 삭제)
    public void save(GameRoom room) {
        String key = KEY_PREFIX + room.getRoomId();
        // Redis에 저장 (Map 형태나 JSON String으로)
        redisTemplate.opsForValue().set(key, room, 1, TimeUnit.HOURS);
    }

    // 방 조회
    public GameRoom findById(String roomId) {
        String key = KEY_PREFIX + roomId;
        // Redis에서 가져와서 GameRoom 객체로 캐스팅
        // (RedisConfig에서 Serializer 설정을 잘 해뒀다면 자동 변환됨)
        return (GameRoom) redisTemplate.opsForValue().get(key);
    }

    // 방 삭제 (게임 끝날 때)
    public void delete(String roomId) {
        redisTemplate.delete(KEY_PREFIX + roomId);
    }
}
