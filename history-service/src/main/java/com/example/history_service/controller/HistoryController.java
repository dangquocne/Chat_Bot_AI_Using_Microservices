package com.example.history_service.controller;

import java.util.List;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
@RequestMapping("/history")
public class HistoryController {
	private final ChatMemory chatMemory;

	public HistoryController(ChatMemory chatMemory) {
		this.chatMemory = chatMemory;
	}

	@GetMapping("/{id}")
	public List<Message> history(@PathVariable String id) {
		return chatMemory.get(id);
	}

}
