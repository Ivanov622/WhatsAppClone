package com.wac.message;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageRequest {
    
    private String content;
    private String senderId;
    private String receiverId;
    private MessageType messageType;
    private String chatId;
}
