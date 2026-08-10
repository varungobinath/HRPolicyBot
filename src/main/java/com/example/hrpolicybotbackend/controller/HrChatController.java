package com.example.hrpolicybotbackend.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/hr")
public class HrChatController {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final QuestionAnswerAdvisor questionAnswerAdvisor;

    private static final double HR_TEMPERATURE = 0.2;
    private static final double GENERAL_TEMPERATURE = 0.9;

    public HrChatController(ChatClient.Builder builder, VectorStore vectorStore, ChatMemory chatMemory) {
        this.vectorStore = vectorStore;
        this.questionAnswerAdvisor = QuestionAnswerAdvisor.builder(vectorStore).build();//create an advisor that knows how to search this particular VectorStore for answers.

        this.chatClient = builder
                .defaultSystem("""
            You are an official HR Assistant for the company.

            Your job is to interact naturally and helpfully with employees
            while also answering questions about company HR policies.

            GENERAL CONVERSATION:
            - Respond naturally to greetings, introductions, thanks, and simple conversation.
            - If an employee tells you their name, acknowledge it naturally.
            - Remember relevant information shared during the conversation.

            HR POLICY QUESTIONS:
            - When an employee asks about company HR policies, answer strictly
              using the provided company HR policy context.
            - Do not invent or assume company policies.
            - If the requested policy information is not available in the
              provided HR policy context, respond exactly:
              "I couldn't find information regarding this in the company HR policy."

            CONVERSATION MEMORY:
            - Use previous messages when they are relevant.

            TONE:
            - Be friendly, professional, respectful, and concise.
            - Do not respond to every message as though it is an HR policy question.
            """)
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(chatMemory).build() // telling for every conversation, use the configured chat memory.
//                        ,QuestionAnswerAdvisor.builder(vectorStore).build()
                )
                .build();
    }

    // API to ask questions about the HR policy
    @PostMapping("/ask")
    public String askHrPolicy(@RequestBody Map<String, Object> map) {
        String conversationId = map.get("conversationId").toString();
        String question = map.get("question").toString();

        boolean isHrQuestion = isHrPolicyQuestion(question);

        ChatOptions.Builder options = ChatOptions.builder()
                .temperature(isHrQuestion ? HR_TEMPERATURE : GENERAL_TEMPERATURE);

//        return chatClient.prompt()
//                .user(question)
//                .advisors(a->a.param(ChatMemory.CONVERSATION_ID, conversationId))
//                .call()
//                .content();
        if (isHrQuestion) {

            // HR question → search HR PDF
            return chatClient.prompt()
                    .user(question)
                    .options(options)
                    .advisors(a -> a
                            .param(ChatMemory.CONVERSATION_ID, conversationId)
                            .advisors(questionAnswerAdvisor) // use rag
                    )
                    .call()
                    .content();

        } else {

            // Normal conversation → don't search HR PDF
            return chatClient.prompt()
                    .user(question)
                    .options(options)
                    .advisors(a -> a
                            .param(ChatMemory.CONVERSATION_ID, conversationId)
                    )
                    .call()
                    .content();
        }
    }

    private boolean isHrPolicyQuestion(String question) {

        String q = question.toLowerCase();

        return q.contains("leave")
                || q.contains("attendance")
                || q.contains("holiday")
                || q.contains("salary")
                || q.contains("pay")
                || q.contains("resignation")
                || q.contains("notice period")
                || q.contains("work from home")
                || q.contains("wfh")
                || q.contains("harassment")
                || q.contains("discrimination")
                || q.contains("bullying")
                || q.contains("performance")
                || q.contains("promotion")
                || q.contains("code of conduct")
                || q.contains("policy")
                || q.contains("maternity")
                || q.contains("paternity")
                || q.contains("benefits")
                || q.contains("rule");
    }

    // Optional API to dynamically add extra policy notes
    @PostMapping("/add-note")
    public String addPolicyNote(@RequestBody String note) {
        vectorStore.add(List.of(new Document(note)));
        return "Note added to HR knowledge base!";
    }
}

// mvn dependency:tree "-Dincludes=org.springframework.ai"
