# Polaris Client (Cataclysm) - Decompiled & Remapped Source Code

Dự án này là mã nguồn hoàn chỉnh của **Polaris Client** (tên mod id trong Fabric là `cataclysm`), đã được dịch ngược từ `PolarisClient.jar` và tự động chuyển đổi sang cấu trúc dự án Fabric Mod 1.21.11 chuẩn, dễ đọc và dễ bảo trì.

## 🛠️ Đặc điểm nổi bật
- **Yarn Mappings 1.21.11**: Toàn bộ mã nguồn Minecraft đã được remap tự động từ định dạng Fabric Intermediary (`class_xxxx`, `field_xxxx`, `method_xxxx`) sang **Yarn mappings** (`MinecraftClient`, `player`, `sendPacket`, v.v.) giúp code cực kỳ dễ hiểu đối với cả con người và AI (LLM).
- **Làm sạch tối đa**: Loại bỏ toàn bộ các comment rác của decompiler, dọn dẹp các tên biến cục bộ bị đặt tên dạng `class_XXXX2` thành camelCase chuẩn (`blockPos2`).
- **DRM Bypass (Offline Mode)**: Client gốc sử dụng Native Protection (`com/adl/nativeprotect`) để check HWID/Username. Mã nguồn đã được cấu hình fallback để hoạt động hoàn toàn ở chế độ offline/mock (tự động gán username="KODEK", role="Admin", v.v. khi không load được thư viện native DLL).

## 📁 Cấu trúc Dự án
```text
PolarisSource/
├── src/
│   └── main/
│       ├── java/          <- Toàn bộ mã nguồn Java sạch (đã remap Yarn)
│       └── resources/     <- Tài nguyên mod (textures, shaders, fabric.mod.json)
├── build.gradle           <- Cấu hình build Gradle sử dụng Loom
├── settings.gradle
├── gradle.properties      <- Khai báo phiên bản Minecraft (1.21.11), Loader, Yarn
└── README.md
```

## 🚀 Hướng dẫn phát triển
Dự án được cấu hình bằng Gradle Loom. Để import và phát triển mã nguồn:

### 1. Yêu cầu hệ thống
- Java Development Kit (JDK) phiên bản 21 trở lên.
- Một IDE hiện đại (khuyến nghị **IntelliJ IDEA**).

### 2. Thiết lập Workspace
Mở IntelliJ IDEA, chọn **Open** và dẫn tới thư mục `PolarisSource`. IntelliJ sẽ tự động tải các dependencies cần thiết và cấu hình Gradle.

Sau khi Gradle sync hoàn tất, chạy lệnh sau trong terminal của IDE để sinh ra các tệp hỗ trợ code-completion:
```bash
gradlew genSources
```

### 3. Biên dịch mod
Để build file jar thành phẩm, chạy lệnh:
```bash
gradlew build
```
File jar sau khi build thành công sẽ nằm trong thư mục `build/libs/`.
