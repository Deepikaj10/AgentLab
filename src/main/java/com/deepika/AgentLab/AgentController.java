package com.deepika.AgentLab;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AgentController {

    private final ChatClient developer;
    private final ChatClient tester;

    public AgentController(ChatClient.Builder builder) {
        this.developer = builder.clone()
                .defaultSystem("You are a senior Java developer. When you write code, save it by calling the writeFile tool. Then reply with one short note.")
                .defaultTools(new FileTools())
                .build();

        this.tester = builder.clone()
                .defaultSystem("You are a careful software tester. Read the code you are given and write test cases for it, including edge cases. Point out any bug you see.")
                .build();
    }

    @GetMapping("/agents")
    public Map<String, String> run(@RequestParam String task) {
        String code = developer.prompt()
                .user(task + "\n\nSave your code using the writeFile tool.")
                .call()
                .content();

        String review = tester.prompt()
                .user("Here is the code to test:\n\n" + code)
                .call()
                .content();

        return Map.of("developer", code, "tester", review);
    }
}