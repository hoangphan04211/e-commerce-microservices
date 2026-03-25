@echo off
setlocal enabledelayedexpansion

set JAVA_BIN="C:\Program Files\Java\jdk-21\bin\java.exe"
set ROOT_DIR=d:\PhanVanHoang_CDWeb2\FileBaiTap\e-commerce-microservices
set MEM_OPTS=-Xmx256m -Xms128m

echo --- KHOI CHAY HE THONG ECOMMERCE MICROSERVICES BY HOANGPHAN ---
echo --- DA TOI UU HOA BO NHO (256MB/Service) ---

:: Bước 1: Dọn dẹp
echo [1/4] Dang don dep cac tien trinh Java cu...
taskkill /F /IM java.exe /T >nul 2>&1
timeout /t 5 >nul

:: Bước 2: Khởi tạo Eureka Server
echo [2/4] Dang khoi chay Eureka Server (Port 8761)...
start "Eureka" /min cmd /c "%JAVA_BIN% -Xmx512m -Xms256m -jar "%ROOT_DIR%\eureka-server\target\eureka-server-0.0.1-SNAPSHOT.jar" > "%ROOT_DIR%\logs\eureka.log" 2>&1"
timeout /t 25

:: Bước 3: Khởi tạo Config Server
echo [3/4] Dang khoi chay Config Server (Port 8888)...
start "Config" /min cmd /c "%JAVA_BIN% %MEM_OPTS% -jar "%ROOT_DIR%\config-server\target\config-server-0.0.1-SNAPSHOT.jar" > "%ROOT_DIR%\logs\config.log" 2>&1"
timeout /t 20

:: Bước 4: Khởi chạy các Service nghiệp vụ
echo [4/4] Dang khoi chay cac service nghiep vu (staggered)...

set SERVICES=user-service product-catalog-service product-recommendation-service inventory-service notification-service payment-service review-service shipping-service order-service

for %%s in (%SERVICES%) do (
    echo Dang bat %%s...
    start "%%s" /min cmd /c "%JAVA_BIN% %MEM_OPTS% -jar "%ROOT_DIR%\%%s\target\%%s-0.0.1-SNAPSHOT.jar" > "%ROOT_DIR%\logs\%%s.log" 2>&1"
    timeout /t 8
)

timeout /t 20
echo [Cuoi cung] Dang bat API Gateway...
start "Gateway" /min cmd /c "%JAVA_BIN% %MEM_OPTS% -jar "%ROOT_DIR%\api-gateway\target\api-gateway-0.0.1-SNAPSHOT.jar" > "%ROOT_DIR%\logs\gateway.log" 2>&1"

echo -----------------------------------------------------------
echo TOAN BO 12 SERVICE DANG CHAY VOI GIOI HAN BO NHO.
echo Dashboard: http://localhost:8761
:: echo Swagger:   http://localhost:8900/swagger-ui.html
echo -----------------------------------------------------------
echo Vui long cho 1-2 phut de cac Service dang ky thanh cong.
echo -----------------------------------------------------------
pause
