package com.tanduu.mafiatest.global.error;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorCode {
    // 400 BAD_REQUEST
    INVALID_INPUT_VALUE(400, "잘못된 입력값입니다."),
    ALREADY_STARTED_GAME(400, "이미 게임이 시작되었습니다."),
    FULL_ROOM(400, "방 인원이 가득 찼습니다."),

    // 404 NOT_FOUND
    ROOM_NOT_FOUND(404, "해당 방을 찾을 수 없습니다."),
    USER_NOT_FOUND(404, "사용자를 찾을 수 없습니다."),

    // 500 INTERNAL_SERVER_ERROR
    INTERNAL_SERVER_ERROR(500, "서버 내부 오류가 발생했습니다.");

    private final int status;
    private final String message;
}
