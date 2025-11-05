package com.example.se181549.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.se181549.Message;

import java.util.ArrayList;
import java.util.List;

public class MessageDAO {
    private DatabaseHelper dbHelper;

    public MessageDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long insertMessage(Message message) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.MESSAGE_ID, message.getId());
        values.put(DatabaseHelper.MESSAGE_GROUP_ID, message.getGroupId());
        values.put(DatabaseHelper.MESSAGE_CONTENT, message.getContent());
        values.put(DatabaseHelper.MESSAGE_SENDER_NAME, message.getSenderName());
        values.put(DatabaseHelper.MESSAGE_SENDER_ID, message.getSenderId());
        values.put(DatabaseHelper.MESSAGE_TIMESTAMP, message.getTimestamp());
        values.put(DatabaseHelper.MESSAGE_TYPE, message.getType());
        
        long result = db.insert(DatabaseHelper.TABLE_MESSAGES, null, values);
        db.close();
        return result;
    }

    public List<Message> getMessagesByGroupId(String groupId) {
        List<Message> messages = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_MESSAGES,
            null,
            DatabaseHelper.MESSAGE_GROUP_ID + "=?",
            new String[]{groupId},
            null, null,
            DatabaseHelper.MESSAGE_TIMESTAMP + " ASC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Message message = extractMessageFromCursor(cursor);
                messages.add(message);
            } while (cursor.moveToNext());
            cursor.close();
        }
        
        db.close();
        return messages;
    }

    private Message extractMessageFromCursor(Cursor cursor) {
        String id = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_ID));
        String groupId = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_GROUP_ID));
        String content = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_CONTENT));
        String senderName = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_SENDER_NAME));
        String senderId = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_SENDER_ID));
        long timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_TIMESTAMP));
        int type = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.MESSAGE_TYPE));
        
        Message message = new Message(id, groupId, content, senderName, senderId, timestamp);
        message.setType(type);
        return message;
    }

    public int deleteMessage(String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
            DatabaseHelper.TABLE_MESSAGES,
            DatabaseHelper.MESSAGE_ID + "=?",
            new String[]{id}
        );
        db.close();
        return result;
    }

    public int deleteMessagesByGroupId(String groupId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
            DatabaseHelper.TABLE_MESSAGES,
            DatabaseHelper.MESSAGE_GROUP_ID + "=?",
            new String[]{groupId}
        );
        db.close();
        return result;
    }

    public void deleteAllMessages() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_MESSAGES, null, null);
        db.close();
    }

    public Message getLatestMessageByGroupId(String groupId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Message message = null;
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_MESSAGES,
            null,
            DatabaseHelper.MESSAGE_GROUP_ID + "=?",
            new String[]{groupId},
            null, null,
            DatabaseHelper.MESSAGE_TIMESTAMP + " DESC",
            "1"
        );

        if (cursor != null && cursor.moveToFirst()) {
            message = extractMessageFromCursor(cursor);
            cursor.close();
        }
        
        db.close();
        return message;
    }
}
