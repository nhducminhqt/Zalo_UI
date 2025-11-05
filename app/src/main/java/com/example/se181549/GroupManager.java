package com.example.se181549;

import java.util.ArrayList;
import java.util.List;

public class GroupManager {
    private static GroupManager instance;
    private List<Group> groupList;

    private GroupManager() {
        groupList = new ArrayList<>();
        loadSampleGroups();
    }

    public static synchronized GroupManager getInstance() {
        if (instance == null) {
            instance = new GroupManager();
        }
        return instance;
    }

    public List<Group> getGroupList() {
        return groupList;
    }

    public void addGroup(Group group) {
        // Add to beginning of list (newest first)
        groupList.add(0, group);
    }

    public void updateGroupLastMessage(String groupId, String message, long timestamp) {
        for (Group group : groupList) {
            if (group.getId().equals(groupId)) {
                group.setLastMessage(message);
                group.setLastMessageTime(timestamp);
                break;
            }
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

        // Create groups
        Group group1 = new Group("1", "MSS301_SUM25", members1);
        group1.setLastMessage("nhất là ngu @Chill Boy");
        group1.setLastMessageTime(System.currentTimeMillis() - 13 * 60 * 60 * 1000);
        group1.setUnreadCount(0);

        Group group2 = new Group("2", "Milano's Club", members2);
        group2.setLastMessage("T Tien: @Phương dạ bếp hết r a");
        group2.setLastMessageTime(System.currentTimeMillis() - 54 * 60 * 1000);
        group2.setUnreadCount(5);

        Group group3 = new Group("3", "Bếp cô Hồng S107 Grand Park", members3);
        group3.setLastMessage("Bếp Cô Hồng Hiệp: BẾP CÔ HỒNG...");
        group3.setLastMessageTime(System.currentTimeMillis() - 60 * 60 * 1000);
        group3.setUnreadCount(5);

        Group group4 = new Group("4", "THÔNG TIN VINHOMES", members1);
        group4.setLastMessage("Khiem: [Hình ảnh] VN48-29x chắn...");
        group4.setLastMessageTime(System.currentTimeMillis() - 2 * 60 * 60 * 1000);
        group4.setUnreadCount(5);

        Group group5 = new Group("5", "Media Box", members2);
        group5.setLastMessage("Báo Mới: Bắt tạm giam điện viên...");
        group5.setLastMessageTime(System.currentTimeMillis() - 12 * 60 * 60 * 1000);
        group5.setUnreadCount(1);

        groupList.add(group1);
        groupList.add(group2);
        groupList.add(group3);
        groupList.add(group4);
        groupList.add(group5);
    }
}
