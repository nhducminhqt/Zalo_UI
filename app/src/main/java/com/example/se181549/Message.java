package com.example.se181549;

import java.io.Serializable;

public class Message implements Serializable {
    public static final int TYPE_SENT = 1;
    public static final int TYPE_RECEIVED = 2;

    private String id;
    private String groupId;
    private String content;
    private String senderName;
    private String senderId;
    private long timestamp;
    private int messageType; // TYPE_SENT or TYPE_RECEIVED

    // Old constructor for backward compatibility
    public Message(String id, String content, String senderName, String senderId, long timestamp, int messageType) {
        this.id = id;
        this.groupId = "";
        this.content = content;
        this.senderName = senderName;
        this.senderId = senderId;
        this.timestamp = timestamp;
        this.messageType = messageType;
    }

    // New constructor with groupId
    public Message(String id, String groupId, String content, String senderName, String senderId, long timestamp) {
        this.id = id;
        this.groupId = groupId;
        this.content = content;
        this.senderName = senderName;
        this.senderId = senderId;
        this.timestamp = timestamp;
        this.messageType = TYPE_RECEIVED; // default
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getMessageType() {
        return messageType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    // Alias for database compatibility
    public int getType() {
        return messageType;
    }

    public void setType(int type) {
        this.messageType = type;
    }
}
