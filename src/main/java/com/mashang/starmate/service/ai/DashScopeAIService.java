package com.mashang.starmate.service.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 阿里云百炼(DashScope) AI 服务
 *
 * <p>业务领域：AI智能分析与推荐</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>调用阿里云百炼平台（DashScope）的通义千问大模型，提供智能分析能力</li>
 *   <li>通过 OpenAI 兼容模式 HTTP API 进行通信，发送用户提示词并获取AI回复</li>
 *   <li>为预约高峰预测、低峰时段推荐、运营分析等业务场景提供底层AI支撑</li>
 * </ul>
 *
 * <p>技术实现：</p>
 * <ul>
 *   <li>使用 Spring RestTemplate 发起 POST 请求到百炼的 /chat/completions 端点</li>
 *   <li>请求格式遵循 OpenAI Chat Completions API 规范（messages 数组、role/content 结构）</li>
 *   <li>API Key、Base URL、Model 等配置通过 application.yml 注入（前缀 dashscope.*）</li>
 * </ul>
 *
 * @author StarMate
 */
@Service
public class DashScopeAIService {

    /** 百炼平台API密钥，用于请求认证（在请求头中以 Bearer Token 方式传递） */
    @Value("${dashscope.api-key}")
    private String apiKey;

    /** 百炼平台基础URL地址，实际请求会拼接 /chat/completions 路径 */
    @Value("${dashscope.base-url}")
    private String baseUrl;

    /** 使用的模型名称，如 qwen-plus、qwen-max 等 */
    @Value("${dashscope.model}")
    private String model;

    /** Spring HTTP客户端，用于发起REST请求到百炼API */
    private final RestTemplate restTemplate;

    /**
     * 构造方法，初始化 RestTemplate 实例。
     * 使用无参构造创建默认配置的 RestTemplate，适合简单的 JSON API 调用场景。
     */
    public DashScopeAIService() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * 发送用户消息到百炼大模型，返回AI回复文本
     *
     * <p>实现思路：</p>
     * <ol>
     *   <li>构造符合 OpenAI Chat Completions API 格式的请求体（model + messages）</li>
     *   <li>设置 HTTP 请求头（Content-Type: application/json, Authentication: Bearer xxx）</li>
     *   <li>通过 RestTemplate 发起 POST 请求到百炼 API</li>
     *   <li>解析响应 JSON，提取 choices[0].message.content 作为AI回复内容</li>
     * </ol>
     *
     * @param userMessage 用户提示词（prompt），描述需要AI完成的任务或回答的问题
     * @return AI 回复的文本内容，直接从响应中提取的 content 字段
     * @throws org.springframework.web.client.RestClientException 当 API 调用失败时抛出（网络异常、认证失败等）
     */
    @SuppressWarnings("unchecked")
    public String chat(String userMessage) {
        // 构建请求体：model（模型名称）+ messages（对话消息列表）
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", model);

        // 构建消息列表：当前只发送单条 user 角色的消息
        List<Map<String, String>> messages = new ArrayList<>();
        Map<String, String> msg = new HashMap<>();
        msg.put("role", "user");           // 角色：用户
        msg.put("content", userMessage);   // 消息内容：用户输入的提示词
        messages.add(msg);
        requestBody.put("messages", messages);

        // 设置 HTTP 请求头
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);         // 内容类型为 JSON
        headers.set("Authentication", "Bearer " + apiKey);           // Bearer Token 认证

        // 包装请求实体
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        // 发送 POST 请求到百炼 API
        ResponseEntity<Map> response = restTemplate.postForEntity(
                baseUrl + "/chat/completions",   // 完整的 API 端点 URL
                entity,                           // 请求实体（含请求体和请求头）
                Map.class                         // 响应体反序列化目标类型
        );

        // 解析响应 JSON，提取 AI 回复内容
        Map<String, Object> body = response.getBody();
        List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
        Map<String, Object> choice = choices.get(0);                    // 取第一个选择
        Map<String, String> message = (Map<String, String>) choice.get("message");
        return message.get("content");                                  // 返回AI回复文本
    }
}
