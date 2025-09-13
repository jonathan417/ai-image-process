package org.example.aiimageprocess.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.chat.completions.ChatCompletionCreateParams;
import com.openai.models.chat.completions.StructuredChatCompletion;
import com.openai.models.chat.completions.StructuredChatCompletionCreateParams;
import org.example.aiimageprocess.model.ImageAnalysisResult;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class AiImageProcessService {

    @Value("${ai.model}")
    private String model;

    @Value("${ai.temperature}")
    private Double temperature;

    @Value("${ai.max-tokens}")
    private Integer maxTokens;

    @Value("${openai.api-key}")
    private String apiKey;

    @Value("${openai.base-url}")
    private String baseUrl;

    @Value("classpath:prompt.txt")
    private Resource promptResource;

    public ImageAnalysisResult processImage(String imageUrl) {
        OpenAIClient client = OpenAIOkHttpClient.builder()
                .apiKey(apiKey)
                .baseUrl(baseUrl)
                .build();

        try {
            String prompt = promptResource.getContentAsString(StandardCharsets.UTF_8);
            StructuredChatCompletionCreateParams<ImageAnalysisResult> params = ChatCompletionCreateParams.builder()
                    .model(model)
                    .temperature(temperature)
                    .maxCompletionTokens(maxTokens)
                    .addUserMessage(prompt + imageUrl)
                    .responseFormat(ImageAnalysisResult.class)
                    .build();

            StructuredChatCompletion<ImageAnalysisResult> chatCompletion = client.chat().completions().create(params);
            return chatCompletion.choices().getFirst().message().content().orElse(null);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process image: " + e.getMessage(), e);
        }

    }
}
