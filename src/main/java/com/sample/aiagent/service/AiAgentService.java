package com.sample.aiagent.service;

import com.sample.aiagent.AppConfig;
import com.sample.aiagent.tool.WeatherTools;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * <p>AI エージェントサービス。</p>
 */
@Service
public class AiAgentService {

    private final AppConfig appConfig;
    private final WeatherTools weatherTools;

    // セッションごとにメモリを保持
    private final Map<String, Assistant> assistantMap = new ConcurrentHashMap<>();

    /**
     * <p>コンストラクタ。</p>
     *
     * @param appConfig アプリケーション設定
     */
    public AiAgentService(AppConfig appConfig) {
        this.appConfig = appConfig;
        this.weatherTools = new WeatherTools();
    }

    /**
     * AIエージェントのインターフェース
     */
    public interface Assistant {
        String chat(String userMessage);
    }

    /**
     * <p>セッションIDに基づいてAssistantを取得（存在しなければ作成）</p>
     */
    public Assistant getAssistant(String sessionId) {
        return assistantMap.computeIfAbsent(sessionId, id -> createAssistant());
    }

    /**
     * <p>新しい Assistant インスタンスを作成する。</p>
     */
    private Assistant createAssistant() {

        // Model の構築
        ChatLanguageModel model = OpenAiChatModel.builder()
                .apiKey(appConfig.getOpenAiApiKey())
                .modelName("gpt-4o-mini")
                //.temperature(0.7)
                .build();

        // Assistant インスタンスの構築
        return AiServices.builder(Assistant.class)
                .chatLanguageModel(model)
                .tools(weatherTools)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .build();
    }

    /**
     * <p>セッションをクリアする。</p>
     */
    public void clearSession(String sessionId) {
        assistantMap.remove(sessionId);
    }

}
