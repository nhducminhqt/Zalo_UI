package com.example.se181549;

import java.io.Serializable;

public class Message implements Serializable {
    public static final int TYPE_SENT = 1;
    public static final int TYPE_RECEIVED = 2;

    private String id;
    private String content;
    private String senderName;
    private String senderId;
    private long timestamp;
    private int messageType; // TYPE_SENT or TYPE_RECEIVED

    public Message(String id, String content, String senderName, String senderId, long timestamp, int messageType) {
        this.id = id;
        this.content = content;
        this.senderName = senderName;
        this.senderId = senderId;
        this.timestamp = timestamp;
        this.messageType = messageType;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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
}
