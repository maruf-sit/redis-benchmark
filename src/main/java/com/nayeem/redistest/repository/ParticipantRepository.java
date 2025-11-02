package com.nayeem.redistest.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.nayeem.redistest.model.Participant;

@Repository
public interface ParticipantRepository extends CrudRepository<Participant, String> {
    
    List<Participant> findByRoomId(String roomId);

    void deleteByRoomId(String roomId);

}
