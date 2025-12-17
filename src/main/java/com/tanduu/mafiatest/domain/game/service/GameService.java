package com.tanduu.mafiatest.domain.game.service;

import com.tanduu.mafiatest.api.dto.request.GameActionReq;
import com.tanduu.mafiatest.domain.game.model.GameRoom;
import com.tanduu.mafiatest.domain.game.model.RoleType;
import com.tanduu.mafiatest.domain.game.role.RoleHandler;
import com.tanduu.mafiatest.infra.redis.GameRoomRedisRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class GameService {

    private final GameRoomRedisRepository gameRoomRepository;
    private final ChatService chatService;
    private final Map<RoleType, RoleHandler> roleHandlers; // OCP: 직업 핸들러 모음

    // 생성자 주입 (Spring이 알아서 List<RoleHandler>를 찾아서 넣어줌)
    public GameService(GameRoomRedisRepository gameRoomRepository
            , ChatService chatService
            , List<RoleHandler> handlers) {
        this.gameRoomRepository = gameRoomRepository;
        this.chatService = chatService;
        // List를 Map<RoleType, RoleHandler> 형태로 변환하여 저장 (쓰기 편하게)
        this.roleHandlers = handlers.stream()
                .collect(Collectors.toMap(RoleHandler::getRoleType, Function.identity()));
    }

    // 1. [SSE 연결] 클라이언트가 접속하면 실행됨
    public SseEmitter connect(String roomId, String userId) {
        // 1. 기본 타임아웃 10분 설정
        SseEmitter emitter = new SseEmitter(60 * 1000L * 10);

        // 2. ChatService에 "이 방(roomId)에 이 사람(emitter) 추가해줘" 요청
        chatService.addEmitter(roomId, emitter);

        // 3. (선택) 연결 성공했다는 더미 데이터 하나 보내줘야 연결이 안 끊김
        try {
            emitter.send(SseEmitter.event().name("connect").data("connected!"));
        } catch (IOException e) {
            emitter.complete();
        }

        return emitter;
    }

    // 2. [행동 처리] 투표, 살인, 치료 등
    public void processAction(String roomId, GameActionReq req) {
        // 1. 방 정보 가져오기 (Redis에서)
        GameRoom room = gameRoomRepository.findById(roomId);
        if (room == null) {
            throw new IllegalArgumentException("방을 찾을 수 없습니다.");
        }

        // 2. 행동 유형이 "NIGHT_ABILITY"라면 직업 핸들러에게 위임
        // (req.getActionType()은 "KILL", "HEAL" 등임)
        // 여기서는 예시로 "플레이어의 직업"을 찾아서 해당 핸들러를 실행하는 로직이 필요함

        // 예시: 요청자의 직업을 가져왔다고 가정 (원래는 room.getPlayers().get(userId).getRole() 해야 함)
        RoleType playerRole = RoleType.MAFIA; // 임시 하드코딩 (나중에 실제 유저 직업으로 교체)

        RoleHandler handler = roleHandlers.get(playerRole);
        if (handler != null) {
            handler.executeNightAbility(room, req.getUserId(), req.getTargetId());
        }

        // 3. 변경된 게임 상태 저장
        gameRoomRepository.save(room);
    }
}
