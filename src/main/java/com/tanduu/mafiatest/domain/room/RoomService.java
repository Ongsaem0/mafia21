package com.tanduu.mafiatest.domain.room;

import com.tanduu.mafiatest.api.dto.response.RoomRes;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
public class RoomService {
    // 임시 메서드들 (에러 방지용)
    public RoomRes createRoom(String title, int maxPlayers) { return null; }
    public List<RoomRes> getAllRooms() { return Collections.emptyList(); }
}
