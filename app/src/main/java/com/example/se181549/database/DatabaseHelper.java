package com.example.se181549.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "zalo_chat.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_CONTACTS = "contacts";
    public static final String TABLE_GROUPS = "groups";
    public static final String TABLE_MESSAGES = "messages";
    public static final String TABLE_GROUP_MEMBERS = "group_members";

    // Contacts table columns
    public static final String CONTACT_ID = "id";
    public static final String CONTACT_NAME = "name";
    public static final String CONTACT_PHONE = "phone";

    // Groups table columns
    public static final String GROUP_ID = "id";
    public static final String GROUP_NAME = "name";
    public static final String GROUP_LAST_MESSAGE = "last_message";
    public static final String GROUP_LAST_MESSAGE_TIME = "last_message_time";
    public static final String GROUP_UNREAD_COUNT = "unread_count";
    public static final String GROUP_AVATAR_URI = "avatar_uri";

    // Messages table columns
    public static final String MESSAGE_ID = "id";
    public static final String MESSAGE_GROUP_ID = "group_id";
    public static final String MESSAGE_CONTENT = "content";
    public static final String MESSAGE_SENDER_NAME = "sender_name";
    public static final String MESSAGE_SENDER_ID = "sender_id";
    public static final String MESSAGE_TIMESTAMP = "timestamp";
    public static final String MESSAGE_TYPE = "type";

    // Group members table columns
    public static final String GM_GROUP_ID = "group_id";
    public static final String GM_CONTACT_ID = "contact_id";

    // Create tables SQL
    private static final String CREATE_CONTACTS_TABLE = 
        "CREATE TABLE " + TABLE_CONTACTS + " (" +
        CONTACT_ID + " TEXT PRIMARY KEY, " +
        CONTACT_NAME + " TEXT NOT NULL, " +
        CONTACT_PHONE + " TEXT" +
        ")";

    private static final String CREATE_GROUPS_TABLE = 
        "CREATE TABLE " + TABLE_GROUPS + " (" +
        GROUP_ID + " TEXT PRIMARY KEY, " +
        GROUP_NAME + " TEXT NOT NULL, " +
        GROUP_LAST_MESSAGE + " TEXT, " +
        GROUP_LAST_MESSAGE_TIME + " INTEGER, " +
        GROUP_UNREAD_COUNT + " INTEGER DEFAULT 0, " +
        GROUP_AVATAR_URI + " TEXT" +
        ")";

    private static final String CREATE_MESSAGES_TABLE = 
        "CREATE TABLE " + TABLE_MESSAGES + " (" +
        MESSAGE_ID + " TEXT PRIMARY KEY, " +
        MESSAGE_GROUP_ID + " TEXT NOT NULL, " +
        MESSAGE_CONTENT + " TEXT NOT NULL, " +
        MESSAGE_SENDER_NAME + " TEXT NOT NULL, " +
        MESSAGE_SENDER_ID + " TEXT NOT NULL, " +
        MESSAGE_TIMESTAMP + " INTEGER NOT NULL, " +
        MESSAGE_TYPE + " INTEGER NOT NULL, " +
        "FOREIGN KEY(" + MESSAGE_GROUP_ID + ") REFERENCES " + TABLE_GROUPS + "(" + GROUP_ID + ")" +
        ")";

    private static final String CREATE_GROUP_MEMBERS_TABLE = 
        "CREATE TABLE " + TABLE_GROUP_MEMBERS + " (" +
        GM_GROUP_ID + " TEXT NOT NULL, " +
        GM_CONTACT_ID + " TEXT NOT NULL, " +
        "PRIMARY KEY(" + GM_GROUP_ID + ", " + GM_CONTACT_ID + "), " +
        "FOREIGN KEY(" + GM_GROUP_ID + ") REFERENCES " + TABLE_GROUPS + "(" + GROUP_ID + "), " +
        "FOREIGN KEY(" + GM_CONTACT_ID + ") REFERENCES " + TABLE_CONTACTS + "(" + CONTACT_ID + ")" +
        ")";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_CONTACTS_TABLE);
        db.execSQL(CREATE_GROUPS_TABLE);
        db.execSQL(CREATE_MESSAGES_TABLE);
        db.execSQL(CREATE_GROUP_MEMBERS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GROUP_MEMBERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MESSAGES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GROUPS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}
