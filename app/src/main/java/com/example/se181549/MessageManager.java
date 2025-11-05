package com.example.se181549;

import android.content.Context;

import com.example.se181549.database.GroupDAO;
import com.example.se181549.database.MessageDAO;

import java.util.ArrayList;
import java.util.List;

public class MessageManager {
    private static MessageManager instance;
    private MessageDAO messageDAO;
    private GroupDAO groupDAO;
    private Context context;

    private MessageManager(Context context) {
        this.context = context.getApplicationContext();
        this.messageDAO = new MessageDAO(this.context);
        this.groupDAO = new GroupDAO(this.context);
    }

    public static synchronized MessageManager getInstance(Context context) {
        if (instance == null) {
            instance = new MessageManager(context);
        }
        return instance;
    }

    public List<Message> getMessagesForGroup(String groupId) {
        List<Message> messages = messageDAO.getMessagesByGroupId(groupId);
        
        // Load sample messages if group has no messages yet
        if (messages.isEmpty()) {
            messages = loadSampleMessagesForGroup(groupId);
            // Save sample messages to database
            for (Message message : messages) {
                messageDAO.insertMessage(message);
            }
        }
        
        return messages;
    }

    public void addMessage(String groupId, Message message) {
        // Save message to database
        messageDAO.insertMessage(message);

        // Update last message in group
        groupDAO.updateGroupLastMessage(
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
            messages.add(new Message("msg_1_1", groupId, "Chào mọi người!", "Nguyễn Văn A", "1", now - 3600000));
            messages.get(0).setType(Message.TYPE_RECEIVED);
            
            messages.add(new Message("msg_1_2", groupId, "Hello các bạn", "Bạn", "current_user", now - 3000000));
            messages.get(1).setType(Message.TYPE_SENT);
            
            messages.add(new Message("msg_1_3", groupId, "Hôm nay họp lúc mấy giờ vậy?", "Trần Thị B", "2", now - 2400000));
            messages.get(2).setType(Message.TYPE_RECEIVED);
            
            messages.add(new Message("msg_1_4", groupId, "2h chiều nhé", "Bạn", "current_user", now - 2100000));
            messages.get(3).setType(Message.TYPE_SENT);
        } else if (groupId.equals("2")) {
            messages.add(new Message("msg_2_1", groupId, "Ai đi chợ giúp mình với", "Phạm Thị D", "4", now - 3600000));
            messages.get(0).setType(Message.TYPE_RECEIVED);
            
            messages.add(new Message("msg_2_2", groupId, "Mình đi nha", "Bạn", "current_user", now - 3000000));
            messages.get(1).setType(Message.TYPE_SENT);
            
            messages.add(new Message("msg_2_3", groupId, "@Phương dạ bếp hết r a", "T Tien", "5", now - 54 * 60 * 1000));
            messages.get(2).setType(Message.TYPE_RECEIVED);
        } else if (groupId.equals("3")) {
            messages.add(new Message("msg_3_1", groupId, "BẾP CÔ HỒNG đang mở cửa", "Bếp Cô Hồng Hiệp", "6", now - 60 * 60 * 1000));
            messages.get(0).setType(Message.TYPE_RECEIVED);
            
            messages.add(new Message("msg_3_2", groupId, "Cảm ơn thông tin!", "Bạn", "current_user", now - 50 * 60 * 1000));
            messages.get(1).setType(Message.TYPE_SENT);
        } else if (groupId.equals("4")) {
            messages.add(new Message("msg_4_1", groupId, "[Hình ảnh] VN48-29x chắn...", "Khiem", "7", now - 2 * 60 * 60 * 1000));
            messages.get(0).setType(Message.TYPE_RECEIVED);
            
            messages.add(new Message("msg_4_2", groupId, "OK đã xem", "Bạn", "current_user", now - 100 * 60 * 1000));
            messages.get(1).setType(Message.TYPE_SENT);
        } else if (groupId.equals("5")) {
            messages.add(new Message("msg_5_1", groupId, "Báo Mới: Bắt tạm giam điện viên...", "Media Bot", "8", now - 12 * 60 * 60 * 1000));
            messages.get(0).setType(Message.TYPE_RECEIVED);
        } else {
            // New group - no messages yet
            messages.add(new Message("welcome_" + groupId, groupId, "Nhóm vừa được tạo. Hãy bắt đầu cuộc trò chuyện!", "Hệ thống", "system", now));
            messages.get(0).setType(Message.TYPE_RECEIVED);
        }

        return messages;
    }

    public void clearMessagesForGroup(String groupId) {
        messageDAO.deleteMessagesByGroupId(groupId);
    }

    public void clearAllMessages() {
        messageDAO.deleteAllMessages();
    }
}
