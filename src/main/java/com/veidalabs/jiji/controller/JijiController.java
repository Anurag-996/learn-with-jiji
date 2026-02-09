package com.veidalabs.jiji.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.veidalabs.jiji.dto.AskJijiRequest;
import com.veidalabs.jiji.dto.AskJijiResponse;
import com.veidalabs.jiji.service.JijiService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/ask-jiji")
public class JijiController {

    private final JijiService jijiService;

    @PostMapping
    public ResponseEntity<AskJijiResponse> ask(@Valid @RequestBody AskJijiRequest request) {
        AskJijiResponse response = jijiService.askJiji(request);
        return ResponseEntity.ok(response);
    }
}
