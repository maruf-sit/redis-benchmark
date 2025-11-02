package com.nayeem.redistest.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RedisHash(value = "participant", timeToLive = 3600)
public class Participant {

    @Id
    private String id; // Format: roomId:participantId

    private String roomId;

    @Indexed
    private String participantId;

    private String name;

    private LocalDateTime joinedAt;

    public Participant(String roomId, String participantId, String name) {
        this.id = roomId + ":" + participantId;
        this.roomId = roomId;
        this.participantId = participantId;
        this.name = name;
        this.joinedAt = LocalDateTime.now();
    }
}
