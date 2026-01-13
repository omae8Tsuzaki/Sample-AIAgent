package com.sample.aiagent.controller;

import com.sample.aiagent.AppConfig;
import com.sample.aiagent.service.AiAgentServiceStab;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * <p>{@link ChatController} のテストを行う。</p>
 *
 * <ul>
 *     <li>{@link #indexSuccess01} 正常系：チャット画面の表示(セッションに会話履歴がない場合)。</li>
 *     <li>{@link #indexSuccess02} 正常系：チャット画面の表示(セッションに会話履歴がある場合)。</li>
 *     <li>{@link #sendMessageSuccess01} 正常系：メッセージ送信の確認。</li>
 * </ul>
 */
public class ChatControllerTest {

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @BeforeEach
    public void setUp() {
        session = new MockHttpSession();
        model = new ConcurrentModel();
    }

    /**
     * <p>正常系：チャット画面の表示(セッションに会話履歴がない場合)。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void indexSuccess01() throws Exception {

        //
        // 事前準備
        //

        ChatController chatController = new ChatController(null);

        //
        // 実行
        //

        String viewName = chatController.index(session, model);

        //
        // 検証
        //

        assertEquals("chat", viewName);
        assertEquals(new ArrayList<ChatController.ChatMessage>(), session.getAttribute("messages"));
    }

    /**
     * <p>正常系：チャット画面の表示(セッションに会話履歴がある場合)。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void indexSuccess02() throws Exception {

        //
        // 事前準備
        //

        ChatController chatController = new ChatController(null);
        // チャット履歴
        List<ChatController.ChatMessage> chatHistory = new ArrayList<>();
        chatHistory.add(new ChatController.ChatMessage("user", "Hello"));
        chatHistory.add(new ChatController.ChatMessage("ai", "bye"));
        // セッションに設定
        session.setAttribute("messages", chatHistory);

        //
        // 実行
        //

        String viewName = chatController.index(session, model);

        //
        // 検証
        //

        assertEquals("chat", viewName);

        assertEquals(chatHistory, session.getAttribute("messages"));
    }

    /**
     * <p>正常系：メッセージ送信の確認。</p>
     *
     * @throws Exception 例外が発生した場合
     */
    @Test
    public void sendMessageSuccess01() throws Exception {

        //
        // 事前準備
        //
        AppConfig appConfig = new AppConfig();

        AiAgentServiceStab aiAgentServiceStab = new AiAgentServiceStab(appConfig);
        ChatController chatController = new ChatController(aiAgentServiceStab);

        //
        // 実行
        //

        String viewName = chatController.sendMessage("Hello", session, model);

        //
        // 検証
        //

        // ビュー名が "chat" であることを確認
        assertEquals("chat", viewName);

        // セッションからメッセージリストを取得
        @SuppressWarnings("unchecked")
        List<ChatController.ChatMessage> messages = (List<ChatController.ChatMessage>) session.getAttribute("messages");

        // メッセージリストが存在し、2つの要素があることを確認
        assertNotNull(messages, "メッセージリストが存在すること");
        assertEquals(2, messages.size(), "メッセージリストに2つの要素があること");

        // 1つ目はユーザーメッセージ
        assertEquals("user", messages.get(0).getSender(), "1つ目のメッセージ送信者がuserであること");
        assertEquals("Hello", messages.get(0).getContent(), "1つ目のメッセージ内容がHelloであること");

        // 2つ目はAI応答
        assertEquals("ai", messages.get(1).getSender(), "2つ目のメッセージ送信者がaiであること");
        assertEquals("こんにちは！何かお手伝いできることはありますか？", messages.get(1).getContent(), "2つ目のメッセージがスタブの応答であること");

        // モデルにメッセージリストが追加されていることを確認
        assertEquals(messages, model.getAttribute("messages"), "モデルにメッセージリストが追加されていること");
    }
}