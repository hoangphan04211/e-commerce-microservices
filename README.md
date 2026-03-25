# Ecommerce Microservices Platform - Modernized by HoangPhan

![Microservices Architecture](https://img.shields.io/badge/Architecture-Microservices-blue)
![Java Version](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7%2B-green)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![SpringDoc](https://img.shields.io/badge/API--Doc-SpringDoc--OpenAPI-brightgreen)

Dự án này là một hệ thống thương mại điện tử (E-commerce) quy mô lớn được thiết kế và hiện đại hóa theo kiến trúc microservices chuyên nghiệp. Toàn bộ mã nguồn đã được nâng cấp lên **Java 21**, tích hợp các cơ chế chịu tải, quản lý cấu hình tập trung và tài liệu API hiện đại.

---

## 🏗️ Kiến trúc Hệ thống (System Architecture)

Hệ thống bao gồm **12 thành phần** chính hoạt động đồng bộ. Dưới đây là sơ đồ luồng dữ liệu và cổng giao tiếp:

```mermaid
graph TD
    Client[Browser/Mobile] --> Gateway[API Gateway :8900]
    Gateway --> Discovery[Eureka Server :8761]
    Gateway --> Config[Config Server :8888]
    
    subgraph "Business Services Layer"
        Gateway --> User[User Service :8811]
        Gateway --> Catalog[Product Catalog :8810]
        Gateway --> Order[Order Service :8813]
        Gateway --> Inventory[Inventory Service :8814]
        Gateway --> Recom[Recommendation :8812]
        Gateway --> Payment[Payment Service :8816]
        Gateway --> Review[Review Service :8817]
        Gateway --> Shipping[Shipping Service :8818]
        Gateway --> Notification[Notification :8815]
    end

    User & Catalog & Order & Inventory & Review & Shipping & Payment --> MySQL[(MySQL Databases)]
```

---

## 🛠️ Danh sách các Service & Cổng (Port Mapping)

| Service Name | Port | Description |
| :--- | :--- | :--- |
| **Eureka Server** | 8761 | Trung tâm quản lý và định danh dịch vụ. |
| **Config Server** | 8888 | Quản lý cấu hình tập trung file `.properties`. |
| **API Gateway** | 8900 | Cổng duy nhất, xử lý Routing & Security. |
| **User Service** | 8811 | Quản lý người dùng và phân quyền. |
| **Product Catalog** | 8810 | Quản lý sản phẩm và danh mục. |
| **Order Service** | 8813 | Xử lý quy trình đặt hàng. |
| **Inventory Service**| 8814 | Quản lý kho hàng & số lượng tồn sản phẩm. |
| **Recommendation** | 8812 | Gợi ý sản phẩm cho người dùng. |
| **Payment Service** | 8816 | Xử lý thanh toán. |
| **Review Service** | 8817 | Quản lý đánh giá & bình luận. |
| **Shipping Service** | 8818 | Quản lý vận chuyển & Tracking đơn hàng. |
| **Notification** | 8815 | Gửi thông báo & email xác nhận. |

---

## 🚀 Tính năng nổi bật & Cải tiến (Modernization)

1.  **Java 21 Upgrade:** Toàn bộ hệ thống chạy trên JDK 21 (LTS) ổn định nhất.
2.  **SpringDoc OpenAPI Integration:** Thay thế Swagger cũ bằng SpringDoc hiện đại, hỗ trợ WebFlux (Gateway).
3.  **Resource Optimization:** Đã tối ưu hóa bộ nhớ JVM cho từng dịch vụ (**256MB RAM/service**) giúp hệ thống chạy ổn định trên máy cá nhân có 8-16GB RAM.
4.  **IP-Based Discovery:** Khắc phục lỗi Discovery trên Windows bằng cách buộc các dịch vụ đăng ký bằng IP thật thay vì hostname Docker.
5.  **Centralized Documentation:** Một hub duy nhất tại Gateway để xem toàn bộ API của hệ thống.
6.  **One-Click Management:** Tích hợp bộ script `.bat` để bật/tắt toàn bộ cluster chỉ với 1 click.

---

## 🎮 Cách khởi chạy (Startup Guide)

### 1. Yêu cầu chuẩn bị
-   **Java JDK 21** cài sẵn.
-   **MySQL Server** (XAMPP hoặc Docker) đang chạy.
-   Tạo đủ 9 Database trong MySQL (xem `test-data.sql`).

### 2. Sử dụng Scripts (Khuyên dùng)
Tôi đã chuẩn bị sẵn các script để việc vận hành Microservices trở nên đơn giản:
-   **Bật toàn bộ:** Chạy file `run_all.bat`. Script sẽ tự động dọn dẹp tiến trình cũ và bật 12 service theo đúng thứ tự (delay 8-20s).
-   **Tắt toàn bộ:** Chạy file `stop_all.bat` để giải phóng RAM ngay lập tức.

### 3. Kiểm tra trang thái
-   **Eureka Dashboard:** [http://localhost:8761](http://localhost:8761) (Toàn bộ 11 app phải hiện **UP**).
-   **Swagger API Docs:** [http://localhost:8900/swagger-ui.html](http://localhost:8900/swagger-ui.html).

---

## 🛡️ Dữ liệu Test (Sample Data)

Hệ thống đã được nạp sẵn dữ liệu mẫu trong file `test-data.sql`:
-   **Admin Account:** `admin / admin123`
-   **User Account:** `hoangphan / password123`
-   **Dữ liệu:** 10 sản phẩm mẫu trong Product Catalog, lịch sử Order và Review tương ứng.

---

## 📜 Bản quyền (License)

Dự án này được modernize và sở hữu bản quyền bởi **HoangPhan**.
Mọi hành vi sao chép hoặc phân phối lại cần có sự đồng ý của tác giả.
© 2026 HoangPhan - All rights reserved.

---
*Next Step: Develop Admin Dashboard Frontend Application.*
