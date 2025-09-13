package org.example.aiimageprocess.controller;

import lombok.RequiredArgsConstructor;
import org.example.aiimageprocess.model.ImageAnalysisResult;
import org.example.aiimageprocess.service.AiImageProcessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiImageProcessController {

    private final AiImageProcessService aiImageProcessService;

    @GetMapping("/process-image")
    public ResponseEntity<ImageAnalysisResult> processImage(@RequestParam String imageUrl) {
        return ResponseEntity.ok(aiImageProcessService.processImage(imageUrl));
    }
}
