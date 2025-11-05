package com.example.se181549.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.se181549.Contact;
import com.example.se181549.Group;

import java.util.ArrayList;
import java.util.List;

public class GroupDAO {
    private DatabaseHelper dbHelper;
    private ContactDAO contactDAO;

    public GroupDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
        contactDAO = new ContactDAO(context);
    }

    public long insertGroup(Group group) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(DatabaseHelper.GROUP_ID, group.getId());
            values.put(DatabaseHelper.GROUP_NAME, group.getName());
            values.put(DatabaseHelper.GROUP_LAST_MESSAGE, group.getLastMessage());
            values.put(DatabaseHelper.GROUP_LAST_MESSAGE_TIME, group.getLastMessageTime());
            values.put(DatabaseHelper.GROUP_UNREAD_COUNT, group.getUnreadCount());
            
            // Add avatar URI if exists
            if (group.getAvatarUrl() != null && !group.getAvatarUrl().isEmpty()) {
                values.put(DatabaseHelper.GROUP_AVATAR_URI, group.getAvatarUrl());
            }
            
            long result = db.insert(DatabaseHelper.TABLE_GROUPS, null, values);
            
            // Insert group members
            if (result != -1 && group.getMembers() != null) {
                for (Contact member : group.getMembers()) {
                    ContentValues memberValues = new ContentValues();
                    memberValues.put(DatabaseHelper.GM_GROUP_ID, group.getId());
                    memberValues.put(DatabaseHelper.GM_CONTACT_ID, member.getId());
                    db.insert(DatabaseHelper.TABLE_GROUP_MEMBERS, null, memberValues);
                }
            }
            
            db.setTransactionSuccessful();
            return result;
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public List<Group> getAllGroups() {
        List<Group> groups = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_GROUPS,
            null, null, null, null, null,
            DatabaseHelper.GROUP_LAST_MESSAGE_TIME + " DESC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                Group group = extractGroupFromCursor(cursor, db);
                groups.add(group);
            } while (cursor.moveToNext());
            cursor.close();
        }
        
        db.close();
        return groups;
    }

    public Group getGroupById(String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Group group = null;
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_GROUPS,
            null,
            DatabaseHelper.GROUP_ID + "=?",
            new String[]{id},
            null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            group = extractGroupFromCursor(cursor, db);
            cursor.close();
        }
        
        db.close();
        return group;
    }

    private Group extractGroupFromCursor(Cursor cursor, SQLiteDatabase db) {
        String id = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.GROUP_ID));
        String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.GROUP_NAME));
        String lastMessage = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.GROUP_LAST_MESSAGE));
        long lastMessageTime = cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.GROUP_LAST_MESSAGE_TIME));
        int unreadCount = cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.GROUP_UNREAD_COUNT));
        
        // Load avatar URI if exists
        String avatarUri = null;
        int avatarIndex = cursor.getColumnIndex(DatabaseHelper.GROUP_AVATAR_URI);
        if (avatarIndex != -1 && !cursor.isNull(avatarIndex)) {
            avatarUri = cursor.getString(avatarIndex);
        }
        
        // Load group members
        List<Contact> members = getGroupMembers(id, db);
        
        Group group = new Group(id, name, members);
        group.setLastMessage(lastMessage);
        group.setLastMessageTime(lastMessageTime);
        group.setUnreadCount(unreadCount);
        if (avatarUri != null) {
            group.setAvatarUrl(avatarUri);
        }
        
        return group;
    }

    private List<Contact> getGroupMembers(String groupId, SQLiteDatabase db) {
        List<Contact> members = new ArrayList<>();
        
        Cursor cursor = db.rawQuery(
            "SELECT c.* FROM " + DatabaseHelper.TABLE_CONTACTS + " c " +
            "INNER JOIN " + DatabaseHelper.TABLE_GROUP_MEMBERS + " gm " +
            "ON c." + DatabaseHelper.CONTACT_ID + " = gm." + DatabaseHelper.GM_CONTACT_ID + " " +
            "WHERE gm." + DatabaseHelper.GM_GROUP_ID + " = ?",
            new String[]{groupId}
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_NAME));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_PHONE));
                members.add(new Contact(id, name, phone));
            } while (cursor.moveToNext());
            cursor.close();
        }
        
        return members;
    }

    public int updateGroupLastMessage(String groupId, String lastMessage, long timestamp) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.GROUP_LAST_MESSAGE, lastMessage);
        values.put(DatabaseHelper.GROUP_LAST_MESSAGE_TIME, timestamp);
        
        int result = db.update(
            DatabaseHelper.TABLE_GROUPS,
            values,
            DatabaseHelper.GROUP_ID + "=?",
            new String[]{groupId}
        );
        db.close();
        return result;
    }

    public int updateGroupUnreadCount(String groupId, int count) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.GROUP_UNREAD_COUNT, count);
        
        int result = db.update(
            DatabaseHelper.TABLE_GROUPS,
            values,
            DatabaseHelper.GROUP_ID + "=?",
            new String[]{groupId}
        );
        db.close();
        return result;
    }

    public int updateGroupName(String groupId, String newName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.GROUP_NAME, newName);
        
        int result = db.update(
            DatabaseHelper.TABLE_GROUPS,
            values,
            DatabaseHelper.GROUP_ID + "=?",
            new String[]{groupId}
        );
        db.close();
        return result;
    }

    public int updateGroupAvatar(String groupId, String avatarUri) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.GROUP_AVATAR_URI, avatarUri);
        
        int result = db.update(
            DatabaseHelper.TABLE_GROUPS,
            values,
            DatabaseHelper.GROUP_ID + "=?",
            new String[]{groupId}
        );
        db.close();
        return result;
    }

    public long addMemberToGroup(String groupId, String contactId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.GM_GROUP_ID, groupId);
        values.put(DatabaseHelper.GM_CONTACT_ID, contactId);
        
        long result = db.insert(DatabaseHelper.TABLE_GROUP_MEMBERS, null, values);
        db.close();
        return result;
    }

    public int removeMemberFromGroup(String groupId, String contactId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        int result = db.delete(
            DatabaseHelper.TABLE_GROUP_MEMBERS,
            DatabaseHelper.GM_GROUP_ID + "=? AND " + DatabaseHelper.GM_CONTACT_ID + "=?",
            new String[]{groupId, contactId}
        );
        db.close();
        return result;
    }

    public int deleteGroup(String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        
        db.beginTransaction();
        try {
            // Delete messages first
            db.delete(
                DatabaseHelper.TABLE_MESSAGES,
                DatabaseHelper.MESSAGE_GROUP_ID + "=?",
                new String[]{id}
            );
            
            // Delete group members
            db.delete(
                DatabaseHelper.TABLE_GROUP_MEMBERS,
                DatabaseHelper.GM_GROUP_ID + "=?",
                new String[]{id}
            );
            
            // Delete group
            int result = db.delete(
                DatabaseHelper.TABLE_GROUPS,
                DatabaseHelper.GROUP_ID + "=?",
                new String[]{id}
            );
            
            db.setTransactionSuccessful();
            return result;
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public void deleteAllGroups() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_GROUP_MEMBERS, null, null);
        db.delete(DatabaseHelper.TABLE_GROUPS, null, null);
        db.close();
    }
}
