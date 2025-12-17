package com.tanduu.mafiatest.api.socket;

import com.tanduu.mafiatest.api.dto.request.GameActionReq;
import com.tanduu.mafiatest.domain.game.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/api/game")
@RequiredArgsConstructor
public class GameSocketController {

    private final GameService gameService;

    // 1. [듣기] 게임방 입장 (SSE 연결)
    // 클라이언트: const eventSource = new EventSource('/api/game/room/{roomId}/connect?userId={myId}');
    @GetMapping(value = "/room/{roomId}/connect", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter connect(@PathVariable String roomId, @RequestParam String userId) {
        return gameService.connect(roomId, userId);
    }

    // 2. [행동] 투표, 살인, 치료 등 (POST 요청)
    // 클라이언트: fetch('/api/game/room/{roomId}/action', { method: 'POST', body: ... })
    @PostMapping("/room/{roomId}/action")
    public void action(@PathVariable String roomId, @RequestBody GameActionReq req) {
        // req.getActionType() -> "VOTE", "KILL", "HEAL"
        gameService.processAction(roomId, req);
    }
}
