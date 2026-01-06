package com.neurofleetx.controller;

import com.neurofleetx.service.ChatbotService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/chatbot")
@CrossOrigin(origins = "http://localhost:5173")
public class ChatbotController {

    @PostMapping("/message")
    public ResponseEntity<Map<String, String>> chat(
            @RequestBody Map<String, String> payload) {

        String message = payload.get("message");
        String reply = ChatbotService.getReply(message);

        Map<String, String> response = new HashMap<>();
        response.put("reply", reply);

        return ResponseEntity.ok(response);
    }
}
