# Ứng dụng quản lý nhóm chat

Ứng dụng Android được phát triển bằng Java để quản lý nhóm chat, tương tự như Zalo.

## Tính năng

### 1. MainActivity

- Màn hình chính với nút "Mở danh bạ"
- Chuyển đến màn hình danh bạ khi nhấn nút

### 2. ContactsActivity (Màn hình danh bạ)

- Hiển thị danh sách contacts dưới dạng RecyclerView
- Toolbar với menu options
- FAB button (Floating Action Button) để mở Popup Menu
- **Popup Menu** chứa các tùy chọn:
  - **Tạo nhóm**: Chuyển đến màn hình tạo nhóm
  - Thêm liên hệ
  - Quét mã QR

### 3. GroupCreateActivity (Màn hình tạo nhóm)

- Nhập tên nhóm (không bắt buộc)
- Hiển thị số thành viên đã chọn
- RecyclerView với checkbox để chọn nhiều contacts
- Nút "Tạo nhóm" để hoàn tất
- Tự động tạo tên nhóm nếu không nhập

## Cấu trúc dự án

```
app/src/main/
├── java/com/example/se181549/
│   ├── MainActivity.java           # Màn hình chính
│   ├── ContactsActivity.java       # Màn hình danh bạ
│   ├── GroupCreateActivity.java    # Màn hình tạo nhóm
│   ├── Contact.java                # Model cho Contact
│   └── ContactAdapter.java         # Adapter cho RecyclerView
├── res/
│   ├── layout/
│   │   ├── activity_main.xml       # Layout màn hình chính
│   │   ├── activity_contacts.xml   # Layout danh bạ
│   │   ├── activity_group_create.xml # Layout tạo nhóm
│   │   └── item_contact.xml        # Layout item contact
│   ├── menu/
│   │   ├── menu_contacts.xml       # Menu options
│   │   └── popup_menu_contacts.xml # Popup menu
│   └── drawable/
│       └── circle_background.xml   # Avatar background
└── AndroidManifest.xml             # Đăng ký Activities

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

1. **Khởi động app** → MainActivity hiển thị
2. **Nhấn "Mở danh bạ"** → Chuyển đến ContactsActivity
3. **Tại ContactsActivity**:
   - Xem danh sách 10 contacts mẫu
   - Nhấn FAB button (dấu +) hoặc menu icon → Hiển thị Popup Menu
4. **Chọn "Tạo nhóm" từ Popup Menu** → Chuyển đến GroupCreateActivity
5. **Tại GroupCreateActivity**:
   - Nhập tên nhóm (tùy chọn)
   - Chọn các contacts bằng checkbox
   - Nhấn "Tạo nhóm" → Hiển thị thông báo thành công

## Công nghệ sử dụng

- **Ngôn ngữ**: Java
- **UI Components**:
  - RecyclerView: Hiển thị danh sách
  - CardView: Card layout cho items
  - Toolbar: Action bar
  - FloatingActionButton: Nút menu nổi
  - PopupMenu: Menu popup
  - Material Design Components

## Mở rộng trong tương lai

- [ ] Kết nối database để lưu nhóm và contacts
- [ ] Thêm chức năng chat
- [ ] Thêm avatar thật từ gallery
- [ ] Tìm kiếm contacts
- [ ] Chỉnh sửa/xóa nhóm
- [ ] Thông báo push
- [ ] Chia sẻ file/hình ảnh

## Yêu cầu hệ thống

- Android SDK 24+ (Android 7.0 Nougat)
- Target SDK 36
- Java 11
- Gradle 8.x

## Tác giả

SE181549 - Android Mobile App Development
