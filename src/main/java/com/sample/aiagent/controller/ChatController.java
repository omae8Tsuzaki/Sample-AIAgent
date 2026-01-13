package com.sample.aiagent.controller;

import com.sample.aiagent.service.AiAgentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>チャットコントローラー。</p>
 * <p>チャット画面の表示とメッセージ送信を処理する。</p>
 */
@Controller
public class ChatController {

    private final AiAgentService aiAgentService;

    public ChatController(AiAgentService aiAgentService) {
        this.aiAgentService = aiAgentService;
    }

    /**
     * <p>チャット画面を表示</p>
     */
    @GetMapping("/")
    public String index(HttpSession session, Model model) {
        // セッションに会話履歴がなければ初期化
        if (session.getAttribute("messages") == null) {
            session.setAttribute("messages", new ArrayList<ChatMessage>());
        }

        @SuppressWarnings("unchecked")
        List<ChatMessage> messages = (List<ChatMessage>) session.getAttribute("messages");
        model.addAttribute("messages", messages);

        // chat.html を表示することを示す
        return "chat";
    }

    /**
     * <p>メッセージを送信</p>
     */
    @PostMapping("/chat")
    public String sendMessage(@RequestParam("message") String userMessage,
                              HttpSession session,
                              Model model) {
        @SuppressWarnings("unchecked")
        List<ChatMessage> messages = (List<ChatMessage>) session.getAttribute("messages");

        if (messages == null) {
            messages = new ArrayList<>();
            session.setAttribute("messages", messages);
        }

        // ユーザーメッセージを追加
        messages.add(new ChatMessage("user", userMessage));

        try {
            // AIエージェントに問い合わせ
            AiAgentService.Assistant assistant = aiAgentService.getAssistant(session.getId());
            String aiResponse = assistant.chat(userMessage);

            // AIの応答を追加
            messages.add(new ChatMessage("ai", aiResponse));
        } catch (Exception e) {
            messages.add(new ChatMessage("ai", "エラーが発生しました: " + e.getMessage()));
            throw new RuntimeException(e);
        }

        model.addAttribute("messages", messages);
        return "chat";
    }

    /**
     * <p>会話履歴をクリア</p>
     */
    @PostMapping("/clear")
    public String clearChat(HttpSession session) {
        session.setAttribute("messages", new ArrayList<ChatMessage>());
        aiAgentService.clearSession(session.getId());
        return "redirect:/";
    }

    /**
     * <p>チャットメッセージのデータクラス</p>
     */
    public static class ChatMessage {
        private final String sender; // "user" or "ai"
        private final String content;

        public ChatMessage(String sender, String content) {
            this.sender = sender;
            this.content = content;
        }

        public String getSender() {
            return sender;
        }

        public String getContent() {
            return content;
        }
    }
}
