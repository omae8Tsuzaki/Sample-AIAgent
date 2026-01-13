package com.sample.aiagent.service;

import com.sample.aiagent.AppConfig;

/**
 * <p>テスト用のAiAgentServiceスタブ。</p>
 * <p>実際のOpenAI APIを呼び出さず、固定の応答を返す。</p>
 */
public class AiAgentServiceStab extends AiAgentService {

    /**
     * <p>コンストラクタ。</p>
     *
     * @param appConfig アプリケーション設定
     */
    public AiAgentServiceStab(AppConfig appConfig) {
        super(appConfig);
    }

    /**
     * <p>テスト用のAssistantを返す。</p>
     * <p>実際のAPIを呼ばず、固定の応答を返すAssistantを生成する。</p>
     */
    @Override
    public Assistant getAssistant(String sessionId) {
        // 固定の応答を返すAssistantを返す
        return userMessage -> "こんにちは！何かお手伝いできることはありますか？";
    }
}
