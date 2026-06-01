package com.openai.models.chat.completions;

import java.util.ArrayList;
import java.util.List;

/**
 * ChatCompletion请求参数（桩代码，需添加OpenAI SDK依赖）
 *
 * @author StarMate
 */
public class ChatCompletionCreateParams {

    private String model;
    private List<Message> messages = new ArrayList<>();

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String model;
        private List<Message> messages = new ArrayList<>();

        public Builder model(String model) { this.model = model; return this; }

        public Builder addUserMessage(String content) {
            Message msg = new Message();
            msg.role = "user";
            msg.content = content;
            messages.add(msg);
            return this;
        }

        public ChatCompletionCreateParams build() {
            ChatCompletionCreateParams params = new ChatCompletionCreateParams();
            params.model = this.model;
            params.messages = this.messages;
            return params;
        }
    }

    public static class Message {
        private String role;
        private String content;
    }
}
