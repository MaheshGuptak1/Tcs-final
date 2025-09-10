@echo off
echo Starting Hotel Management System Microservices...

echo Starting Hotel Service...
start "Hotel Service" cmd /k "cd hotel-service && mvn spring-boot:run"

timeout /t 5 /nobreak > nul

echo Starting RoomType Service...
start "RoomType Service" cmd /k "cd roomtype-service && mvn spring-boot:run"

timeout /t 5 /nobreak > nul

echo Starting Room Service...
start "Room Service" cmd /k "cd room-service && mvn spring-boot:run"

timeout /t 5 /nobreak > nul

echo Starting Booking Service...
start "Booking Service" cmd /k "cd booking-service && mvn spring-boot:run"

timeout /t 10 /nobreak > nul

echo Starting API Gateway...
start "API Gateway" cmd /k "cd gateway && mvn spring-boot:run"

echo All services are starting...
echo API Gateway: http://localhost:8080
echo Hotel Service: http://localhost:8081
echo RoomType Service: http://localhost:8082
echo Room Service: http://localhost:8083
echo Booking Service: http://localhost:8084

pause