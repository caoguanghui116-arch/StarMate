package com.openai.client.okhttp;

import com.openai.client.OpenAIClient;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

/**
 * OpenAI OkHttp客户端（桩代码，需添加OpenAI SDK依赖）
 *
 * @author StarMate
 */
public class OpenAIOkHttpClient implements OpenAIClient {

    private final String apiKey;
    private final String baseUrl;

    private OpenAIOkHttpClient(Builder builder) {
        this.apiKey = builder.apiKey;
        this.baseUrl = builder.baseUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public Chat chat() {
        return new OkHttpChat();
    }

    private class OkHttpChat implements Chat {
        @Override
        public Completions completions() {
            return params -> {
                throw new UnsupportedOperationException("OpenAI SDK未集成，请添加openai-java依赖");
            };
        }
    }

    public static class Builder {
        private String apiKey;
        private String baseUrl;

        public Builder apiKey(String apiKey) { this.apiKey = apiKey; return this; }
        public Builder baseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }
        public OpenAIOkHttpClient build() { return new OpenAIOkHttpClient(this); }
    }
}
