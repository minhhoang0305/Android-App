# APPMOBILE

Ứng dụng mobile kết hợp API backend để quản lý và xử lý dữ liệu. Dự án bao gồm ứng dụng Android native và server API Express.js với cơ sở dữ liệu MySQL.

## 📋 Tổng quan dự án

**APPMOBILE** là một hệ thống hai chiều gồm:
- **API**: Server backend xây dựng với Express.js, cung cấp các endpoint cho ứng dụng mobile
- **APP**: Ứng dụng Android native (Gradle-based)
- **Database**: MySQL với các bảng dữ liệu được quản lý

## 📁 Cấu trúc dự án

```
APPMOBILE/
├── API/                          # Backend server
│   ├── src/
│   │   ├── server.js            # Entry point của server
│   │   ├── config/
│   │   │   ├── db_quanao.js     # Database configuration
│   │   │   └── viewEngine.js    # Template engine config
│   │   ├── controller/          # Business logic
│   │   │   └── homeController.js
│   │   ├── routes/              # API routes
│   │   │   └── mobile.js
│   │   ├── middlewares/         # Express middlewares
│   │   │   └── upload.js
│   │   └── public/              # Static files
│   │       └── img/
│   ├── package.json             # Node.js dependencies
│   └── .env                      # Environment variables (không upload)
│
├── APP/                          # Android Application
│   ├── app/
│   │   ├── src/
│   │   │   ├── main/            # Application code
│   │   │   ├── test/
│   │   │   └── androidTest/
│   │   ├── build.gradle.kts
│   │   └── google-services.json
│   ├── build.gradle.kts
│   ├── settings.gradle.kts
│   └── local.properties         # Local config (không upload)
│
├── data.sql                      # Database schema
├── .gitignore                    # Git ignore file
└── README.md                     # This file
```

## 🚀 Yêu cầu hệ thống

### Cho API Backend:
- **Node.js**: v14 hoặc cao hơn
- **npm**: v6 hoặc cao hơn
- **MySQL**: v5.7 hoặc cao hơn
- **Git**: Để quản lý version

### Cho Android App:
- **Java JDK**: 11 hoặc cao hơn
- **Android SDK**: API level 24+
- **Android Studio**: Phiên bản mới nhất (tùy chọn)
- **Gradle**: v7.x (có thể tự động tải)

## 📦 Cài đặt

### 1️⃣ Clone repository
```bash
git clone <your-repo-url>
cd APPMOBILE
```

### 2️⃣ Cài đặt API Backend
```bash
cd API
npm install
```

### 3️⃣ Cài đặt Android App
```bash
cd APP
./gradlew build
```

## ⚙️ Cấu hình

### Cấu hình API Backend

1. Tạo file `.env` trong thư mục `API/`:
```env
PORT=8888
HOST_NAME=localhost
DB_HOST=localhost
DB_USER=root
DB_PASSWORD=your_password
DB_NAME=your_database_name
```

2. Nhập database schema:
```bash
mysql -u root -p your_database_name < data.sql
```

### Cấu hình Android App

Thay đổi base URL trong API client configuration để trỏ đến server API của bạn.

## ▶️ Chạy ứng dụng

### Chạy API Backend

**Development mode (tự động reload):**
```bash
cd API
npm run dev
```

**Production mode:**
```bash
cd API
npm start
```

Server sẽ chạy trên: `http://localhost:8888`

### Chạy Android App

**Build và run trên emulator:**
```bash
cd APP
./gradlew build
./gradlew installDebug
```

**Build APK release:**
```bash
cd APP
./gradlew assembleRelease
```

## 🛠️ Công nghệ sử dụng

### Backend:
- **Express.js** - Web framework
- **MySQL2** - Database driver
- **Multer** - File upload handling
- **CORS** - Cross-Origin Resource Sharing
- **EJS** - Template engine
- **Axios** - HTTP client
- **VNPay** - Payment integration
- **Express-session** - Session management
- **Nodemon** - Development auto-reload

### Frontend (Mobile):
- **Android SDK** - Native Android development
- **Gradle** - Build system
- **Java** - Programming language

## 📝 Hướng dẫn sử dụng

### API Endpoints

API chính nằm trong `routes/mobile.js`. Một số endpoint cơ bản:
- `GET /api` - Health check
- Xem file `routes/mobile.js` để biết chi tiết các endpoint

### Upload Files

Chức năng upload file được xử lý bởi middleware `upload.js` sử dụng Multer. File được lưu trong thư mục `public/img/`.

## 🔐 Bảo mật

⚠️ **QUAN TRỌNG**: Không bao giờ commit các file sau lên GitHub:
- `.env` (chứa credentials)
- `local.properties`
- `google-services.json`
- `node_modules/`
- `build/`

Các file này đã được thêm vào `.gitignore`.

## 📚 Tài liệu thêm

- [Express.js Documentation](https://expressjs.com/)
- [Android Developer Guide](https://developer.android.com/guide)
- [MySQL Documentation](https://dev.mysql.com/doc/)

## 🤝 Đóng góp

Để đóng góp vào dự án:

1. Fork repository
2. Tạo branch mới (`git checkout -b feature/amazing-feature`)
3. Commit changes (`git commit -m 'Add amazing feature'`)
4. Push to branch (`git push origin feature/amazing-feature`)
5. Tạo Pull Request

## 📄 License

Dự án này sử dụng license ISC. Xem file LICENSE để biết chi tiết.

## 👤 Tác giả

**jaharu** - Tác giả chính

## 📞 Liên hệ

Để được hỗ trợ, vui lòng tạo issue hoặc liên hệ trực tiếp với tác giả.
