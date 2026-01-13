package com.sample.aiagent;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <p>{@link AppConfig} のテストを行う。</p>
 *
 * <ul>
 *     <li>{@link #getterSuccess01} 正常系：getter メソッドの確認。</li>
 * </ul>
 */
@SpringBootTest
public class AppConfigTest {

    // AppConfig を自動注入
    @Autowired
    private AppConfig appConfig;

    /**
     * <p>正常系：getter メソッドの確認。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void getterSuccess01() throws Exception {

        //
        // 実行・検証
        //

        assertEquals("dummy-key", appConfig.getOpenAiApiKey());
    }
}