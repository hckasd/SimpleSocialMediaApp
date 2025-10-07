package com.example.simplesocialmediaapp.Models;

public class MessageModel {
    private String messageId;
    private String senderId;
    private String message;

    public MessageModel(String message, String messageId, String senderId) {
        this.message = message;
        this.messageId = messageId;
        this.senderId = senderId;
    }

    public MessageModel(String messageId) {
        this.messageId = messageId;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
