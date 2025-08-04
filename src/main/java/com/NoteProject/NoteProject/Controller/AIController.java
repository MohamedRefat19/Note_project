package com.NoteProject.NoteProject.Controller;

import com.NoteProject.NoteProject.Service.OpenAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/AI")
public class AIController {
    @Autowired
    private OpenAIService openAIService ;
    @PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
    @PostMapping("/summarize")
    public ResponseEntity<String> summarize(@RequestBody Map<String, String> body) {
        String content = body.get("content");
        String result = openAIService.summarize(content);
        return ResponseEntity.ok(result);
    }
}
