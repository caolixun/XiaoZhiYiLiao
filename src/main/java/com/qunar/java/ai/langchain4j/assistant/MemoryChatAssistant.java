package com.qunar.java.ai.langchain4j.assistant;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

// 智能体
@AiService(
        wiringMode = EXPLICIT,
        chatMemory = "chatMemory",
        chatModel = "qwenChatModel"
)
public interface MemoryChatAssistant {
//    {{it}}表示这里唯一的参数的占位符
//    @UserMessage("你是我的好朋友，请用湖南话回答问题，并且添加一些表情符号。 {{it}}")
//    String chat(String message);

//    多个参数使用@V
    @UserMessage("你是我的好朋友，请用湖南话回答问题，并且添加一些表情符号。 {{message}}")
    String chat(@V("message")String message);
}