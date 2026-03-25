# Implementation Plan - Admin Dashboard (CoreUI React)

Xây dựng giao diện quản trị (Admin Dashboard) chuyên nghiệp tích hợp hoàn toàn với hệ thống 12 Microservices hiện có.

## User Review Required

> [!IMPORTANT]
> - Dự án sẽ sử dụng **CoreUI React v5** (phiên bản mới nhất tương thích React 18).
> - Tất cả các API call sẽ đi qua **API Gateway (Port 8900)**.
> - Cần cài đặt **Node.js 20+** trên máy bạn để khởi tạo dự án.

## Implementation Phases

### 🟢 Giai đoạn 1: Khởi tạo & Layout Cơ bản (Foundation)
- [ ] Khởi tạo dự án: `npx -y create-vite-app@latest ecommerce-admin-web --template react`
- [ ] Cài đặt UI Kit: `@coreui/react`, `@coreui/coreui`, `@coreui/icons-react`, `axios`, `react-router-dom`.
- [ ] Thiết lập Layout: Sidebar, Header, Footer theo chuẩn CoreUI.

### 🟡 Giai đoạn 2: Đăng nhập & Bảo mật (Authentication)
- [ ] Xây dựng trang Login UI và logic kết nối `user-service` (Port 8900).
- [ ] Quản lý JWT (Login/Logout) và Route Guarding.

### 🔵 Giai đoạn 3: Dashboard & Thống kê (View)
- [ ] Trang Dashboard tổng quan.
- [ ] Tích hợp biểu đồ Chart.js hiển thị dữ liệu từ Order & User services.

### 🟠 Giai đoạn 4: Quản lý Sản phẩm (CRUD operations)
- [ ] Module quản lý Product Catalog (CRUD) và Inventory (Stock updates).

### 🔴 Giai đoạn 5: Vận hành & Đánh giá (Operations)
- [ ] Module quản lý Order & Shipping Status.
- [ ] Review moderation system.

## Verification Plan

### Automated Tests
- Kiểm tra Build thành công với Vite.
- Kiểm tra kết nối API Gateway (Ping test).

### Manual Verification
- Đăng nhập Admin thành công.
- CRUD sản phẩm và kiểm tra dữ liệu thay đổi trong MySQL Dashboard.
- Cập nhật kho và xem thay đổi ngay lập tức.
