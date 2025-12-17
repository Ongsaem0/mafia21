package com.tanduu.mafiatest.api.socket;

import com.tanduu.mafiatest.api.dto.request.ChatReq;
import com.tanduu.mafiatest.domain.game.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatSocketController {

    private final ChatService chatService;

    // [채팅 보내기]
    // 클라이언트가 POST로 메시지를 보내면 -> ChatService가 SSE 연결된 모든 사람에게 뿌려줌
    @PostMapping("/room/{roomId}")
    public void sendChat(@PathVariable String roomId, @RequestBody ChatReq req) {
        chatService.broadcastMessage(roomId, req);
    }
}
