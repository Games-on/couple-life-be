package com.couplelife.rpg.controller;

import com.couplelife.rpg.dto.interaction.ChatMessageDto;
import com.couplelife.rpg.dto.interaction.PositionSyncDto;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameWebSocketController {

    @MessageMapping("/room/{roomId}/move")
    @SendTo("/topic/room/{roomId}/movement")
    public PositionSyncDto handlePlayerMovement(
            @DestinationVariable String roomId,
            PositionSyncDto movement
    ) {
        return movement;
    }

    @MessageMapping("/room/{roomId}/chat")
    @SendTo("/topic/room/{roomId}/chat")
    public ChatMessageDto handlePlayerChat(
            @DestinationVariable String roomId,
            ChatMessageDto chat
    ) {
        return chat;
    }
}
