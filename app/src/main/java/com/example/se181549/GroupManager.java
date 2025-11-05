package com.example.se181549;

import android.content.Context;

import com.example.se181549.database.ContactDAO;
import com.example.se181549.database.GroupDAO;

import java.util.ArrayList;
import java.util.List;

public class GroupManager {
    private static GroupManager instance;
    private GroupDAO groupDAO;
    private ContactDAO contactDAO;
    private Context context;

    private GroupManager(Context context) {
        this.context = context.getApplicationContext();
        this.groupDAO = new GroupDAO(this.context);
        this.contactDAO = new ContactDAO(this.context);
        loadSampleGroupsIfNeeded();
    }

    public static synchronized GroupManager getInstance(Context context) {
        if (instance == null) {
            instance = new GroupManager(context);
        }
        return instance;
    }

    public List<Group> getGroupList() {
        return groupDAO.getAllGroups();
    }

    public void addGroup(Group group) {
        // Save all contacts first
        for (Contact member : group.getMembers()) {
            Contact existingContact = contactDAO.getContactById(member.getId());
            if (existingContact == null) {
                contactDAO.insertContact(member);
            }
        }
        // Save group
        groupDAO.insertGroup(group);
    }

    public void updateGroupLastMessage(String groupId, String message, long timestamp) {
        groupDAO.updateGroupLastMessage(groupId, message, timestamp);
    }

    public void deleteGroup(String groupId) {
        groupDAO.deleteGroup(groupId);
    }

    public void updateGroupName(String groupId, String newName) {
        groupDAO.updateGroupName(groupId, newName);
    }

    public void updateGroupAvatar(String groupId, String avatarUri) {
        groupDAO.updateGroupAvatar(groupId, avatarUri);
    }

    public void addMemberToGroup(String groupId, String contactId) {
        // Ensure contact exists
        Contact contact = contactDAO.getContactById(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found: " + contactId);
        }
        groupDAO.addMemberToGroup(groupId, contactId);
    }

    public void removeMemberFromGroup(String groupId, String contactId) {
        groupDAO.removeMemberFromGroup(groupId, contactId);
    }

    public Group getGroupById(String groupId) {
        return groupDAO.getGroupById(groupId);
    }

    public List<Contact> getAllContacts() {
        return contactDAO.getAllContacts();
    }

    private void loadSampleGroupsIfNeeded() {
        // Only load sample data if database is empty
        if (groupDAO.getAllGroups().isEmpty()) {
            loadSampleGroups();
        }
    }

    private void loadSampleGroups() {
        // Create sample contacts for groups
        List<Contact> members1 = new ArrayList<>();
        members1.add(new Contact("1", "Nguyễn Văn A", "0901234567"));
        members1.add(new Contact("2", "Trần Thị B", "0912345678"));
        members1.add(new Contact("3", "Lê Văn C", "0923456789"));

        List<Contact> members2 = new ArrayList<>();
        members2.add(new Contact("4", "Phạm Thị D", "0934567890"));
        members2.add(new Contact("5", "Hoàng Văn E", "0945678901"));

        List<Contact> members3 = new ArrayList<>();
        members3.add(new Contact("6", "Vũ Thị F", "0956789012"));
        members3.add(new Contact("7", "Đỗ Văn G", "0967890123"));
        members3.add(new Contact("8", "Bùi Thị H", "0978901234"));
        members3.add(new Contact("9", "Đinh Văn I", "0989012345"));

        // Save all contacts first
        for (Contact contact : members1) {
            contactDAO.insertContact(contact);
        }
        for (Contact contact : members2) {
            if (contactDAO.getContactById(contact.getId()) == null) {
                contactDAO.insertContact(contact);
            }
        }
        for (Contact contact : members3) {
            if (contactDAO.getContactById(contact.getId()) == null) {
                contactDAO.insertContact(contact);
            }
        }

        // Create and save groups
        Group group1 = new Group("1", "MSS301_SUM25", members1);
        group1.setLastMessage("nhất là ngu @Chill Boy");
        group1.setLastMessageTime(System.currentTimeMillis() - 13 * 60 * 60 * 1000);
        group1.setUnreadCount(0);
        groupDAO.insertGroup(group1);

        Group group2 = new Group("2", "Milano's Club", members2);
        group2.setLastMessage("T Tien: @Phương dạ bếp hết r a");
        group2.setLastMessageTime(System.currentTimeMillis() - 54 * 60 * 1000);
        group2.setUnreadCount(5);
        groupDAO.insertGroup(group2);

        Group group3 = new Group("3", "Bếp cô Hồng S107 Grand Park", members3);
        group3.setLastMessage("Bếp Cô Hồng Hiệp: BẾP CÔ HỒNG...");
        group3.setLastMessageTime(System.currentTimeMillis() - 60 * 60 * 1000);
        group3.setUnreadCount(5);
        groupDAO.insertGroup(group3);

        Group group4 = new Group("4", "THÔNG TIN VINHOMES", members1);
        group4.setLastMessage("Khiem: [Hình ảnh] VN48-29x chắn...");
        group4.setLastMessageTime(System.currentTimeMillis() - 2 * 60 * 60 * 1000);
        group4.setUnreadCount(5);
        groupDAO.insertGroup(group4);

        Group group5 = new Group("5", "Media Box", members2);
        group5.setLastMessage("Báo Mới: Bắt tạm giam điện viên...");
        group5.setLastMessageTime(System.currentTimeMillis() - 12 * 60 * 60 * 1000);
        group5.setUnreadCount(1);
        groupDAO.insertGroup(group5);
    }
}
