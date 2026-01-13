package com.sample.aiagent;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

/**
 * <p>アプリケーションの設定クラス。</p>
 */
@Configuration
public class AppConfig {

    /**
     * <p>OpenAI の APIキー。</p>
     */
    @Value("${ai-agent.openai.api-key}")
    private String openAiApiKey;

    /**
     * <p>OpenAI の APIキーを取得する。</p>
     *
     * @return OpenAI の APIキー
     */
    public String getOpenAiApiKey() {
        return openAiApiKey;
    }
}
