# MDFARM

Hệ thống quản lý trang trại chăn nuôi lợn, gồm giao diện web và REST API. MDFARM hỗ trợ theo dõi đàn, chuồng trại, sức khỏe, sinh sản, kho vật tư và nhân sự.

## Mục lục

- [Chức năng](#chức-năng)
- [Công nghệ](#công-nghệ)
- [Cấu trúc dự án](#cấu-trúc-dự-án)
- [Yêu cầu](#yêu-cầu)
- [Cài đặt và chạy local](#cài-đặt-và-chạy-local)
- [Kiểm thử và build](#kiểm-thử-và-build)
- [Tài liệu API](#tài-liệu-api)
- [Bảo mật cấu hình](#bảo-mật-cấu-hình)

## Chức năng

- Dashboard với KPI, biểu đồ và cảnh báo.
- Quản lý lợn, giống, đàn lợn con, chuồng, khu vực, tăng trưởng và điều chuyển.
- Theo dõi bệnh, điều trị, tiêm phòng và đề xuất loại thải.
- Quản lý phối giống, chu kỳ sinh sản, nái mang thai, đẻ và tinh dịch.
- Quản lý tồn kho, phiếu nhập, hao hụt, kho và nhà cung cấp.
- Quản lý nhân viên, lịch làm việc, khách hàng, nhập hàng và xuất hàng.
- Đăng nhập, đăng ký, xác thực JWT và tích hợp Google OAuth2.

## Công nghệ

| Thành phần | Công nghệ |
| --- | --- |
| Frontend | Next.js 15, React 19, TypeScript, Tailwind CSS |
| Backend | Java 17, Spring Boot 3.2, Spring Security, Spring Data JPA |
| Cơ sở dữ liệu | PostgreSQL |
| Cache | Redis |
| Tài liệu API | Springdoc OpenAPI / Swagger UI |

## Cấu trúc dự án

```text
.
├── fe_MDFARM/
│   └── src/
│       ├── app/          # Trang và định tuyến Next.js
│       ├── modules/      # Các module nghiệp vụ
│       └── shared/       # API client, component và tiện ích dùng chung
└── be_MDFARM/
    └── maodien_be/
        └── src/
            ├── main/     # Ứng dụng Spring Boot, API và cấu hình
            └── test/     # Kiểm thử backend
```

## Yêu cầu

- Node.js LTS và npm.
- JDK 17.
- PostgreSQL và Redis.
- Google OAuth credentials nếu sử dụng đăng nhập Google.

## Cài đặt và chạy local

Các lệnh dưới đây dùng PowerShell và giả định bạn đang ở thư mục gốc của repository. PostgreSQL và Redis cần được khởi động riêng trước khi chạy ứng dụng.

### Backend

```powershell
cd be_MDFARM\maodien_be
Copy-Item .env.example .env
```

Tạo database `maodien` trong PostgreSQL trước khi chạy backend. `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USERNAME` và `DB_PASSWORD` là các biến kết nối mà ứng dụng sử dụng.

Chạy API từ thư mục `be_MDFARM\maodien_be`:

```powershell
.\gradlew.bat bootRun
```

### Frontend

Mở một PowerShell khác tại thư mục gốc của repository:

```powershell
cd fe_MDFARM
Copy-Item .env.example .env.local
```

Đặt URL backend local trong `fe_MDFARM\.env.local`:

```dotenv
NEXT_PUBLIC_API_URL=http://localhost:8083
```

Cài dependencies và chạy frontend:

```powershell
npm ci
npm run dev
```

Mở `http://localhost:3000`. Frontend dùng biến `NEXT_PUBLIC_API_URL` để chuyển tiếp request API đến backend.

## Kiểm thử và build

Chạy từ thư mục frontend:

```powershell
npm run lint
npm run build
```

Chạy từ thư mục backend:

```powershell
.\gradlew.bat test
.\gradlew.bat bootJar
```

Các integration test cần Docker có thể chạy bằng task:

```powershell
.\gradlew.bat integrationTest
```

## Tài liệu API

Khi backend đang chạy:

- Swagger UI: `http://localhost:8083/swagger-ui.html`
- Health check: `http://localhost:8083/actuator/health`