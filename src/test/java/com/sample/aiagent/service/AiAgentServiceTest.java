package com.sample.aiagent.service;

import com.sample.aiagent.AppConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <p>{@link AiAgentService} のテストを行う。</p>
 *
 * <ul>
 *     <li>{@link #getAssistantSuccess01} 正常系：getAssistant メソッドの確認。</li>
 *     <li>{@link #clearSessionSuccess01} 正常系：clearSession メソッドの確認。</li>
 * </ul>
 */
@SpringBootTest
public class AiAgentServiceTest {

    // AppConfig を自動注入
    @Autowired
    private AppConfig appConfig;


    /**
     * <p>正常系：getAssistant メソッドの確認。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void getAssistantSuccess01() throws Exception {

        //
        // 準備
        //

        AiAgentService aiAgentService = new AiAgentService(appConfig);

        //
        // 実行
        //

        AiAgentService.Assistant assistant1 = aiAgentService.getAssistant("session-001");
        AiAgentService.Assistant assistant2 = aiAgentService.getAssistant("session-002");

        //
        // 検証
        //

        assertSame(assistant1, aiAgentService.getAssistant("session-001"));
        assertNotSame(assistant1, assistant2);
    }

    /**
     * <p>正常系：clearSession メソッドの確認。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void clearSessionSuccess01() throws Exception {

        //
        // 準備
        //

        AiAgentService aiAgentService = new AiAgentService(appConfig);
        AiAgentService.Assistant assistant1 = aiAgentService.getAssistant("session-001");

        //
        // 実行
        //

        aiAgentService.clearSession("session-001");

        //
        // 検証
        //

        // clearSession後に同じセッションIDでgetAssistantを呼ぶと、新しいインスタンスが返される
        AiAgentService.Assistant assistant2 = aiAgentService.getAssistant("session-001");
        assertNotNull(assistant2, "clearSession後も新しいAssistantが取得できること");
        assertNotSame(assistant1, assistant2, "clearSession後は異なるAssistantインスタンスが返されること");
    }

}