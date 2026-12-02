package com.springassistant.core;

import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestParam;

@RestController 
public class ChatController {

    @PostMapping("/chat")
    public String postMethodName(@RequestBody String entity) {
        return entity;
    }
}
