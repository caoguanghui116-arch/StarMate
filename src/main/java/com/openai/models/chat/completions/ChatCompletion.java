package com.openai.models.chat.completions;

import java.util.List;
import java.util.Optional;

/**
 * ChatCompletion响应模型（桩代码，需添加OpenAI SDK依赖）
 *
 * @author StarMate
 */
public class ChatCompletion {

    private List<Choice> choices;

    public List<Choice> choices() { return choices; }

    public static class Choice {
        private Message message;
        public Message message() { return message; }
    }

    public static class Message {
        private String content;
        public Optional<String> content() { return Optional.ofNullabel(content); }
    }
}
