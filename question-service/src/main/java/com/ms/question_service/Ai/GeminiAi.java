package com.ms.question_service.Ai;

import com.google.common.collect.ImmutableList;
import com.google.genai.Client;
import com.google.genai.ResponseStream;
import com.google.genai.types.*;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

public class GeminiAi {

    private static String getAiRes(String userPrompt, String aiSystemInstruction, String apiKey) {
        Client client = Client.builder().apiKey(apiKey).build();
        Gson gson = new Gson();
        String model = "gemini-2.5-flash-lite";

        List<Content> contents = ImmutableList.of(
                Content.builder()
                        .role("user")
                        .parts(ImmutableList.of(
                                Part.fromText(userPrompt)
                        ))
                        .build()
        );
        GenerateContentConfig config = GenerateContentConfig.builder().systemInstruction(Content.fromParts(
                        Part.fromText(aiSystemInstruction)))
                .thinkingConfig(ThinkingConfig.builder().thinkingBudget(0).build())
                .build();
        String responseText = null;
        try {
            GenerateContentResponse response = client.models.generateContent(model, contents, config);
            responseText = response.text();
        } catch (Exception err) {
            return responseText;
        }
        return responseText;
    }

    public static String getQuestionByTopic(String Topic) {
        String apiKey = "AIzaSyBPzfSSXzqFa_RK0fUzNOCehNOxBD3gyG4";
        String aiSystemInstruction = """
                        You're a expert in question maker in given topic. i will give you a topic bases on you can
                        make question along with 4 options and  answer. give me question maintain with following json
                        structure. here the structure [ {"question": <put question here>, "options":{"one":<option>,
                        "two":<option>, "three":<option> ,"four":<option>},"answer":"one"}]
                """;
        String aiRes = GeminiAi.getAiRes(Topic, aiSystemInstruction, apiKey);
        return aiRes;

    }
}
