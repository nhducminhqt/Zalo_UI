package com.example.se181549.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.se181549.Contact;

import java.util.ArrayList;
import java.util.List;

public class ContactDAO {
    private DatabaseHelper dbHelper;

    public ContactDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public long insertContact(Contact contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.CONTACT_ID, contact.getId());
        values.put(DatabaseHelper.CONTACT_NAME, contact.getName());
        values.put(DatabaseHelper.CONTACT_PHONE, contact.getPhoneNumber());
        
        long result = db.insert(DatabaseHelper.TABLE_CONTACTS, null, values);
        db.close();
        return result;
    }

    public List<Contact> getAllContacts() {
        List<Contact> contacts = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_CONTACTS,
            null, null, null, null, null,
            DatabaseHelper.CONTACT_NAME + " ASC"
        );

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String id = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_NAME));
                String phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_PHONE));
                
                Contact contact = new Contact(id, name, phone);
                contacts.add(contact);
            } while (cursor.moveToNext());
            cursor.close();
        }
        
        db.close();
        return contacts;
    }

    public Contact getContactById(String id) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Contact contact = null;
        
        Cursor cursor = db.query(
            DatabaseHelper.TABLE_CONTACTS,
            null,
            DatabaseHelper.CONTACT_ID + "=?",
            new String[]{id},
            null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_NAME));
            String phone = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.CONTACT_PHONE));
            contact = new Contact(id, name, phone);
            cursor.close();
        }
        
        db.close();
        return contact;
    }

    public int deleteContact(String id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(
            DatabaseHelper.TABLE_CONTACTS,
            DatabaseHelper.CONTACT_ID + "=?",
            new String[]{id}
        );
        db.close();
        return result;
    }

    public int updateContact(Contact contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.CONTACT_NAME, contact.getName());
        values.put(DatabaseHelper.CONTACT_PHONE, contact.getPhoneNumber());
        
        int result = db.update(
            DatabaseHelper.TABLE_CONTACTS,
            values,
            DatabaseHelper.CONTACT_ID + "=?",
            new String[]{contact.getId()}
        );
        db.close();
        return result;
    }

    public void deleteAllContacts() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DatabaseHelper.TABLE_CONTACTS, null, null);
        db.close();
    }
}
