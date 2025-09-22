package com.example.chat_service.controller;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.chat_service.service.ChatService;

import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;
//    private final ChatMemory chatMemory;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
        
    }


//    @PostMapping("/chat")
//    public String chat(@RequestParam String message) {
//        return chatService.chat(message);
//    }
//
//    @GetMapping("/stream")
//    public Flux<String> chatWithStream(@RequestParam String message) {
//
//        return  chatService.chatWithStream(message);
//    }



    @PostMapping()
    public Flux<String> chatWithImage(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "message", required = false) String message) {

        if (file != null && !file.isEmpty()) {
            // xử lý trường hợp có ảnh (có thể kèm message hoặc không)
            return chatService.chatWithImage(file, message);
        }

        if (message != null && !message.isBlank()) {
            // xử lý text
            return chatService.chatWithStream(message);
        }


        return Flux.just(" Bạn chưa nhập tin nhắn hoặc chọn ảnh.");
    }


    


}
