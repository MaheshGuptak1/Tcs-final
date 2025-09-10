#!/bin/bash

echo "Starting Hotel Management System Microservices..."

echo "Starting Hotel Service..."
gnome-terminal -- bash -c "cd hotel-service && mvn spring-boot:run; exec bash"

sleep 5

echo "Starting RoomType Service..."
gnome-terminal -- bash -c "cd roomtype-service && mvn spring-boot:run; exec bash"

sleep 5

echo "Starting Room Service..."
gnome-terminal -- bash -c "cd room-service && mvn spring-boot:run; exec bash"

sleep 5

echo "Starting Booking Service..."
gnome-terminal -- bash -c "cd booking-service && mvn spring-boot:run; exec bash"

sleep 10

echo "Starting API Gateway..."
gnome-terminal -- bash -c "cd gateway && mvn spring-boot:run; exec bash"

echo "All services are starting..."
echo "API Gateway: http://localhost:8080"
echo "Hotel Service: http://localhost:8081"
echo "RoomType Service: http://localhost:8082"
echo "Room Service: http://localhost:8083"
echo "Booking Service: http://localhost:8084"