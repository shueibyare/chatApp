package com.example.ChatApp.repository;

import com.example.ChatApp.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatRoomRepository extends JpaRepository<ChatRoom,Long> {
    Optional<ChatRoom> findBySenderIdAndReceiverId(String senderId, String receiverId);
}
