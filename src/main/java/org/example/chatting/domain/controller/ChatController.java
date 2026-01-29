package org.example.chatting.domain.controller;

import lombok.RequiredArgsConstructor;
import org.example.chatting.common.entity.ChatMessage;
import org.example.chatting.common.entity.User;
import org.example.chatting.domain.model.ChatMessageDto;
import org.example.chatting.domain.repository.ChatMessageRepository;
import org.example.chatting.domain.repository.UserRepository;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatMessageRepository chatMessageRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;


    @MessageMapping("/chat.send")
    public void send(ChatMessageDto dto) {

        User sender= userRepository
            .findById(dto.getSenderId())
            .orElseThrow();

        ChatMessage message= new ChatMessage(sender, dto.getContent());

        chatMessageRepository.save(message);

        messagingTemplate.convertAndSend("/sub/chat", dto);
    }
}