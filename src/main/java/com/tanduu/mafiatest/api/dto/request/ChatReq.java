package com.tanduu.mafiatest.api.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ChatReq {
    private String roomId;
    private String senderId;    // 보낸 사람
    private String content;     // 메시지 내용
}
