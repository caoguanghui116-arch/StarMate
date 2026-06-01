package com.openai.client;

/**
 * OpenAI客户端接口（桩代码，需添加OpenAI SDK依赖）
 *
 * @author StarMate
 */
public interface OpenAIClient {
    Chat chat();
    interface Chat {
        Completions completions();
    }
    interface Completions {
        com.openai.models.chat.completions.ChatCompletion create(
                com.openai.models.chat.completions.ChatCompletionCreateParams params);
    }
}
