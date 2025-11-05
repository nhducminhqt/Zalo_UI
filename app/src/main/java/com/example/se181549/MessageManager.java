package com.example.se181549;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MessageManager {
    private static MessageManager instance;
    private Map<String, List<Message>> groupMessagesMap; // groupId -> List of messages

    private MessageManager() {
        groupMessagesMap = new HashMap<>();
    }

    public static synchronized MessageManager getInstance() {
        if (instance == null) {
            instance = new MessageManager();
        }
        return instance;
    }

    public List<Message> getMessagesForGroup(String groupId) {
        if (!groupMessagesMap.containsKey(groupId)) {
            groupMessagesMap.put(groupId, loadSampleMessagesForGroup(groupId));
        }
        return groupMessagesMap.get(groupId);
    }

    public void addMessage(String groupId, Message message) {
        List<Message> messages = getMessagesForGroup(groupId);
        messages.add(message);

        // Update last message in group
        GroupManager.getInstance().updateGroupLastMessage(
            groupId,
            message.getContent(),
            message.getTimestamp()
        );
    }

    private List<Message> loadSampleMessagesForGroup(String groupId) {
        List<Message> messages = new ArrayList<>();
        long now = System.currentTimeMillis();

        // Load sample messages for existing groups
        if (groupId.equals("1")) {
            messages.add(new Message("1", "Chào mọi người!", "Nguyễn Văn A", "1", now - 3600000, Message.TYPE_RECEIVED));
            messages.add(new Message("2", "Hello các bạn", "Bạn", "current_user", now - 3000000, Message.TYPE_SENT));
            messages.add(new Message("3", "Hôm nay họp lúc mấy giờ vậy?", "Trần Thị B", "2", now - 2400000, Message.TYPE_RECEIVED));
            messages.add(new Message("4", "2h chiều nhé", "Bạn", "current_user", now - 2100000, Message.TYPE_SENT));
        } else if (groupId.equals("2")) {
            messages.add(new Message("1", "Ai đi chợ giúp mình với", "Phạm Thị D", "4", now - 3600000, Message.TYPE_RECEIVED));
            messages.add(new Message("2", "Mình đi nha", "Bạn", "current_user", now - 3000000, Message.TYPE_SENT));
            messages.add(new Message("3", "@Phương dạ bếp hết r a", "T Tien", "5", now - 54 * 60 * 1000, Message.TYPE_RECEIVED));
        } else if (groupId.equals("3")) {
            messages.add(new Message("1", "BẾP CÔ HỒNG đang mở cửa", "Bếp Cô Hồng Hiệp", "6", now - 60 * 60 * 1000, Message.TYPE_RECEIVED));
            messages.add(new Message("2", "Cảm ơn thông tin!", "Bạn", "current_user", now - 50 * 60 * 1000, Message.TYPE_SENT));
        } else if (groupId.equals("4")) {
            messages.add(new Message("1", "[Hình ảnh] VN48-29x chắn...", "Khiem", "7", now - 2 * 60 * 60 * 1000, Message.TYPE_RECEIVED));
            messages.add(new Message("2", "OK đã xem", "Bạn", "current_user", now - 100 * 60 * 1000, Message.TYPE_SENT));
        } else if (groupId.equals("5")) {
            messages.add(new Message("1", "Báo Mới: Bắt tạm giam điện viên...", "Media Bot", "8", now - 12 * 60 * 60 * 1000, Message.TYPE_RECEIVED));
        } else {
            // New group - no messages yet
            messages.add(new Message("welcome", "Nhóm vừa được tạo. Hãy bắt đầu cuộc trò chuyện!", "Hệ thống", "system", now, Message.TYPE_RECEIVED));
        }

        return messages;
    }

    public void clearMessagesForGroup(String groupId) {
        groupMessagesMap.remove(groupId);
    }

    public void clearAllMessages() {
        groupMessagesMap.clear();
    }
}
