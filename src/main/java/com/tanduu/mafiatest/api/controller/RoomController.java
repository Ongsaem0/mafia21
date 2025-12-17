package com.tanduu.mafiatest.api.controller;

import com.tanduu.mafiatest.api.dto.request.CreateRoomReq;
import com.tanduu.mafiatest.api.dto.response.RoomRes;
import com.tanduu.mafiatest.domain.room.RoomService; // (가정)
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    // 1. 방 생성 (POST /api/rooms)
    @PostMapping
    public ResponseEntity<RoomRes> createRoom(@RequestBody CreateRoomReq request) {
        RoomRes newRoom = roomService.createRoom(request.getTitle(), request.getMaxPlayers());
        return ResponseEntity.ok(newRoom);
    }

    // 2. 방 목록 조회 (GET /api/rooms)
    @GetMapping
    public ResponseEntity<List<RoomRes>> getRoomList() {
        return ResponseEntity.ok(roomService.getAllRooms());
    }
}
