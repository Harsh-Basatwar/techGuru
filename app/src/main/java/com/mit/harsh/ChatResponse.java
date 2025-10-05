package com.mit.harsh;

import java.util.List;

public class ChatResponse {
    public List<Choice> choices;

    public static class Choice {
        public Message message;
        public String finish_reason;
        public Integer index;
    }

    public static class Message {
        public String role;
        public String content;
    }
}
