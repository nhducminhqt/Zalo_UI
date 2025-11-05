package com.example.se181549;

import java.util.HashMap;
import java.util.Map;

public class ChatBackgroundManager {
    private static ChatBackgroundManager instance;
    private Map<String, String> chatBackgrounds; 

    private ChatBackgroundManager() {
        chatBackgrounds = new HashMap<>();
    }

    public static synchronized ChatBackgroundManager getInstance() {
        if (instance == null) {
            instance = new ChatBackgroundManager();
        }
        return instance;
    }

    public void setChatBackground(String groupId, String imageUri) {
        chatBackgrounds.put(groupId, imageUri);
    }

    public String getChatBackground(String groupId) {
        return chatBackgrounds.get(groupId);
    }

    public void removeChatBackground(String groupId) {
        chatBackgrounds.remove(groupId);
    }

    public boolean hasChatBackground(String groupId) {
        return chatBackgrounds.containsKey(groupId);
    }
}
