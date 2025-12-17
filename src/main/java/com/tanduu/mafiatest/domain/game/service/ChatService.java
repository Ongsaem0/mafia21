package com.tanduu.mafiatest.domain.game.service;

import com.tanduu.mafiatest.api.dto.request.ChatReq;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@RequiredArgsConstructor
public class ChatService {

    // 방 번호(roomId) -> 접속자들의 귀(SseEmitter) 리스트
    // 메모리에 저장하므로 서버 껐다 켜면 사라짐 (테스트용으로 적합)
    private final Map<String, List<SseEmitter>> roomEmitters = new ConcurrentHashMap<>();

    // 1. 사용자가 방에 들어오면 SSE 연결을 저장해둠
    public void addEmitter(String roomId, SseEmitter emitter) {
        // 방이 없으면 새로 만들고, 있으면 리스트 가져오기
        roomEmitters.computeIfAbsent(roomId, k -> new CopyOnWriteArrayList<>()).add(emitter);

        // 연결이 끊기거나 에러나면 리스트에서 제거 (메모리 누수 방지)
        emitter.onCompletion(() -> removeEmitter(roomId, emitter));
        emitter.onTimeout(() -> removeEmitter(roomId, emitter));
        emitter.onError((e) -> removeEmitter(roomId, emitter));
    }

    // 2. 채팅 메시지를 받아서 방에 있는 모든 사람에게 뿌림
    public void broadcastMessage(String roomId, ChatReq req) {
        List<SseEmitter> emitters = roomEmitters.get(roomId);
        if (emitters != null) {
            for (SseEmitter emitter : emitters) {
                try {
                    emitter.send(SseEmitter.event()
                            .name("chat")        // 프론트에서 eventSource.addEventListener('chat', ...) 로 받음
                            .data(req));         // 메시지 내용 (JSON으로 자동 변환됨)
                } catch (IOException e) {
                    // 전송 실패한 연결은 죽은 연결로 간주하고 삭제
                    removeEmitter(roomId, emitter);
                }
            }
        }
    }

    private void removeEmitter(String roomId, SseEmitter emitter) {
        List<SseEmitter> emitters = roomEmitters.get(roomId);
        if (emitters != null) {
            emitters.remove(emitter);
        }
    }
}
