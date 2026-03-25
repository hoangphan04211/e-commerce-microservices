-- --- FINAL SCHEMA-PERFECT TEST DATA ---
SET FOREIGN_KEY_CHECKS = 0;

-- 1. USER SERVICE
USE users;
DELETE FROM users;
INSERT INTO users (id, user_name, user_password, active) VALUES 
(1, 'admin', 'admin123', 1),
(2, 'hoangphan', 'password123', 1),
(3, 'nguyenvana', 'password123', 1),
(4, 'lethib', 'password123', 1),
(5, 'phamvanc', 'password123', 1);

-- 2. CATALOG SERVICE (Database: product_catalog, Table: products)
-- Schema: id, availability, category, discription, price, product_name, stock_quantity, image_url
USE product_catalog;
DELETE FROM products;
INSERT INTO products (id, availability, category, discription, price, product_name, stock_quantity, image_url) VALUES 
(1, 1, 'Laptops', 'Intel Core i9, RTX 4080, 32GB RAM', 2500.00, 'Laptop Gaming Asus ROG', 5, 'https://example.com/rog.jpg'),
(2, 1, 'Phones', 'Apple A17 Pro, 256GB, Blue Titanium', 1200.00, 'iPhone 15 Pro Max', 10, 'https://example.com/iphone15.jpg'),
(3, 1, 'Audio', 'Noise Cancelling Wireless Headphones', 350.00, 'Sony WH-1000XM5', 20, 'https://example.com/sony.jpg'),
(4, 1, 'Laptops', '14 inch, 16GB RAM, 512GB SSD', 1800.00, 'MacBook Pro M3', 8, 'https://example.com/macbook.jpg'),
(5, 1, 'Phones', 'AI Phone, 512GB, Titanium Black', 1100.00, 'Samsung Galaxy S24 Ultra', 12, 'https://example.com/s24.jpg'),
(6, 1, 'Gaming', 'Portable Gaming Console with OLED screen', 350.00, 'Nintendo Switch OLED', 15, 'https://example.com/switch.jpg'),
(7, 1, 'Monitors', '27 inch, IPS, USB-C Charging', 500.00, 'Monitor LG Ultrafine 4K', 7, 'https://example.com/lg.jpg'),
(8, 1, 'Accessories', 'Mechanical Keyboard, QMK/VIA support', 160.00, 'Keyboard Keychron Q1', 30, 'https://example.com/q1.jpg'),
(9, 1, 'Accessories', 'Ergonomic Wireless Mouse', 99.00, 'Mouse Logitech MX Master 3S', 25, 'https://example.com/mx3s.jpg'),
(10, 1, 'Gaming', 'Digital Edition Console', 450.00, 'Sony PlayStation 5', 4, 'https://example.com/ps5.jpg');

-- 3. INVENTORY SERVICE
USE inventory;
DELETE FROM inventory;
INSERT INTO inventory (id, product_id, quantity) VALUES 
(1, 1, 5), (2, 2, 10), (3, 3, 20), (4, 4, 8), (5, 5, 12),
(6, 6, 15), (7, 7, 7), (8, 8, 30), (9, 9, 25), (10, 10, 4);

-- 4. ORDER SERVICE
-- Schema: id, ordered_date, status, total, user_id, shipping_address, payment_method, tracking_number
USE orders;
DELETE FROM orders;
INSERT INTO orders (id, ordered_date, status, total, user_id, shipping_address, payment_method, tracking_number) VALUES 
(1, '2026-03-25', 'PAID', 2500.00, 2, 'Ho Chi Minh City, Vietnam', 'CREDIT_CARD', 'TRK-ADMIN123'),
(2, '2026-03-25', 'PENDING', 1200.00, 3, 'Hanoi, Vietnam', 'COD', NULL);

-- 5. PAYMENT SERVICE
USE payments;
DELETE FROM payments;
INSERT INTO payments (id, order_id, amount, status, transaction_id) VALUES 
(1, 1, 2500.00, 'SUCCESS', 'TXN-99887766');

-- 6. SHIPPING SERVICE (Create if not exists)
USE shipping;
CREATE TABLE IF NOT EXISTS shipping (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT NOT NULL,
    tracking_number VARCHAR(255) UNIQUE,
    status VARCHAR(50),
    carrier VARCHAR(100),
    updated_at DATETIME
);
DELETE FROM shipping;
INSERT INTO shipping (id, order_id, tracking_number, status, carrier, updated_at) VALUES 
(1, 1, 'TRK-ADMIN123', 'SHIPPED', 'Viettel Post', NOW());

-- 7. REVIEWS SERVICE (Create if not exists)
USE reviews;
CREATE TABLE IF NOT EXISTS reviews (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    rating INT NOT NULL,
    comment VARCHAR(1000),
    created_at DATETIME
);
DELETE FROM reviews;
INSERT INTO reviews (id, product_id, user_id, rating, comment, created_at) VALUES 
(1, 1, 2, 5, 'Xịn xò, đóng gói kỹ.', NOW()),
(2, 2, 3, 4, 'Máy đẹp nhưng giá hơi hơi cao.', NOW()),
(3, 3, 4, 5, 'Chống ồn tuyệt đỉnh.', NOW());

-- 8. RECOMMENDATION SERVICE (Sync products)
USE product_recommendations;
DELETE FROM products;
INSERT INTO products (id, product_name) VALUES 
(1, 'Laptop Gaming Asus ROG'),
(2, 'iPhone 15 Pro Max');

SET FOREIGN_KEY_CHECKS = 1;
