# Ứng dụng quản lý nhóm chat

Ứng dụng Android được phát triển bằng Java để quản lý nhóm chat, tương tự như Zalo.

## Tính năng

### 1. MainActivity - Màn hình chính

- Nút "Tin nhắn nhóm" - Mở danh sách các nhóm chat
- Nút "Danh bạ" - Mở danh sách liên hệ

### 2. GroupListActivity - Danh sách nhóm (Trang chủ)

- Hiển thị danh sách các nhóm chat giống Zalo
- Hiển thị tin nhắn cuối, thời gian, số thành viên
- Badge thông báo tin nhắn chưa đọc
- **Click vào nhóm** → Chuyển đến màn hình chat nhóm
- FAB button để tạo nhóm mới

### 3. GroupChatActivity - Màn hình chat nhóm

- Hiển thị danh sách tin nhắn (RecyclerView)
- Tin nhắn gửi (màu xanh, bên phải)
- Tin nhắn nhận (màu trắng, bên trái, có avatar + tên người gửi)
- Input để nhập tin nhắn
- Nút gửi tin nhắn
- Thông tin nhóm trên header (số thành viên)
- Giao diện giống Zalo/Messenger

### 4. ContactsActivity - Màn hình danh bạ

- Hiển thị danh sách contacts
- Toolbar với menu options
- FAB button với **Popup Menu**:
  - **Tạo nhóm**: Chuyển đến màn hình tạo nhóm
  - Thêm liên hệ
  - Quét mã QR

### 5. GroupCreateActivity - Màn hình tạo nhóm

- Nhập tên nhóm (không bắt buộc)
- Hiển thị số thành viên đã chọn
- RecyclerView với checkbox để chọn nhiều contacts
- Nút "Tạo nhóm" → Tạo nhóm và **chuyển ngay vào màn hình chat**
- Tự động tạo tên nhóm nếu không nhập

## Cấu trúc dự án

```
app/src/main/
├── java/com/example/se181549/
│   ├── MainActivity.java           # Màn hình chính
│   ├── GroupListActivity.java      # Danh sách nhóm (trang chủ)
│   ├── GroupChatActivity.java      # Màn hình chat nhóm
│   ├── ContactsActivity.java       # Màn hình danh bạ
│   ├── GroupCreateActivity.java    # Màn hình tạo nhóm
│   ├── Contact.java                # Model cho Contact
│   ├── Group.java                  # Model cho Group
│   ├── Message.java                # Model cho Message
│   ├── ContactAdapter.java         # Adapter cho contacts
│   ├── GroupAdapter.java           # Adapter cho groups
│   └── MessageAdapter.java         # Adapter cho messages
├── res/
│   ├── layout/
│   │   ├── activity_main.xml           # Layout màn hình chính
│   │   ├── activity_group_list.xml     # Layout danh sách nhóm
│   │   ├── activity_group_chat.xml     # Layout chat nhóm
│   │   ├── activity_contacts.xml       # Layout danh bạ
│   │   ├── activity_group_create.xml   # Layout tạo nhóm
│   │   ├── item_group.xml              # Layout item nhóm
│   │   ├── item_contact.xml            # Layout item contact
│   │   ├── item_message_sent.xml       # Layout tin nhắn gửi
│   │   └── item_message_received.xml   # Layout tin nhắn nhận
│   ├── menu/
│   │   ├── menu_contacts.xml           # Menu options
│   │   └── popup_menu_contacts.xml     # Popup menu
│   └── drawable/
│       ├── circle_background.xml           # Avatar background
│       ├── circle_badge.xml                # Badge thông báo
│       ├── message_input_background.xml    # Input tin nhắn
│       ├── message_sent_background.xml     # Background tin gửi
│       └── message_received_background.xml # Background tin nhận
└── AndroidManifest.xml                 # Đăng ký Activities
```

## Cách chạy ứng dụng

### 1. Sync project với Gradle

```bash
./gradlew clean
./gradlew build
```

### 2. Chạy trên Android Studio

1. Mở project trong Android Studio
2. Chờ Gradle sync hoàn tất
3. Kết nối thiết bị Android hoặc khởi động emulator
4. Nhấn nút "Run" (Shift+F10) hoặc menu Run > Run 'app'

### 3. Chạy từ command line

```bash
./gradlew installDebug
```

## Luồng hoạt động

### Luồng 1: Xem danh sách nhóm và chat

1. **Khởi động app** → MainActivity hiển thị
2. **Nhấn "Tin nhắn nhóm"** → GroupListActivity hiển thị danh sách nhóm
3. **Click vào một nhóm** → GroupChatActivity mở màn hình chat
4. **Tại màn hình chat**:
   - Xem lịch sử tin nhắn
   - Nhập và gửi tin nhắn mới
   - Tin nhắn của bạn hiển thị bên phải (màu xanh)
   - Tin nhắn người khác hiển thị bên trái (màu trắng, có tên)

### Luồng 2: Tạo nhóm mới

1. **Từ MainActivity** → Nhấn "Danh bạ" → ContactsActivity
2. **Nhấn FAB button** → Popup Menu hiển thị
3. **Chọn "Tạo nhóm"** → GroupCreateActivity
4. **Chọn contacts và tạo nhóm** → Tự động chuyển đến GroupChatActivity
5. **Bắt đầu chat** trong nhóm vừa tạo

## Giao diện

### Màn hình danh sách nhóm (GroupListActivity)

- Giống giao diện Zalo: danh sách nhóm với avatar tròn
- Hiển thị: tên nhóm, tin nhắn cuối, thời gian
- Badge đỏ với số tin nhắn chưa đọc
- Thông tin số thành viên

### Màn hình chat (GroupChatActivity)

- Background giống Messenger (#ECE5DD)
- Tin nhắn gửi: bong bóng xanh (#0084FF), căn phải
- Tin nhắn nhận: bong bóng trắng, căn trái, có avatar tròn + tên người gửi
- Thời gian hiển thị dưới mỗi tin nhắn
- Input bar cố định ở dưới cùng với nút gửi

## Công nghệ sử dụng

- **Ngôn ngữ**: Java
- **UI Components**:
  - RecyclerView: Hiển thị danh sách (nhóm, contacts, tin nhắn)
  - CardView: Card layout cho items
  - Toolbar: Action bar
  - FloatingActionButton: Nút tạo nhóm
  - PopupMenu: Menu popup
  - Material Design Components
  - Multiple ViewTypes: Tin nhắn gửi/nhận khác layout

## Mở rộng trong tương lai

- [ ] Kết nối database để lưu nhóm, contacts và tin nhắn
- [ ] Realtime chat với Firebase/Socket
- [ ] Gửi hình ảnh, file, sticker
- [ ] Thêm avatar thật từ gallery/camera
- [ ] Tìm kiếm tin nhắn, contacts
- [ ] Chỉnh sửa/xóa/rời nhóm
- [ ] Thông báo push
- [ ] Xem thành viên nhóm
- [ ] Đổi tên nhóm, avatar nhóm
- [ ] Tin nhắn voice, video call

## Yêu cầu hệ thống

- Android SDK 24+ (Android 7.0 Nougat)
- Target SDK 36
- Java 11
- Gradle 8.x

## Tác giả

SE181549 - Android Mobile App Development
