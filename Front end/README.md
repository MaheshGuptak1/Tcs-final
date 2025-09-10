# Hotel Management System - Microservices

A Spring Boot microservices application for hotel management with API Gateway, built using H2 database with file persistence.

## Architecture

- **API Gateway** (Port 8080): Routes requests to microservices
- **Hotel Service** (Port 8081): Manages hotels
- **RoomType Service** (Port 8082): Manages room types
- **Room Service** (Port 8083): Manages rooms and room status
- **Booking Service** (Port 8084): Manages bookings and check-in/check-out

## Prerequisites

- Java 17+
- Maven 3.6+

## Quick Start

### 1. Build the Project
```bash
mvn clean install
```

### 2. Start All Services

**Terminal 1 - API Gateway:**
```bash
cd gateway
mvn spring-boot:run
```

**Terminal 2 - Hotel Service:**
```bash
cd hotel-service
mvn spring-boot:run
```

**Terminal 3 - RoomType Service:**
```bash
cd roomtype-service
mvn spring-boot:run
```

**Terminal 4 - Room Service:**
```bash
cd room-service
mvn spring-boot:run
```

**Terminal 5 - Booking Service:**
```bash
cd booking-service
mvn spring-boot:run
```

### 3. Verify Services
- API Gateway: http://localhost:8080
- Hotel Service: http://localhost:8081
- RoomType Service: http://localhost:8082
- Room Service: http://localhost:8083
- Booking Service: http://localhost:8084

## API Endpoints

All requests go through the API Gateway at `http://localhost:8080`

### Hotel Management
```bash
# Create Hotel
curl -X POST http://localhost:8080/api/hotels \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Grand Hotel",
    "city": "New York",
    "address": "123 Main St",
    "status": "ACTIVE"
  }'

# Get All Hotels
curl http://localhost:8080/api/hotels

# Get Hotel by ID
curl http://localhost:8080/api/hotels/1

# Update Hotel
curl -X PUT http://localhost:8080/api/hotels/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Grand Hotel Updated",
    "city": "New York",
    "address": "123 Main St",
    "status": "ACTIVE"
  }'

# Delete Hotel (only if no active bookings)
curl -X DELETE http://localhost:8080/api/hotels/1
```

### Room Type Management
```bash
# Create Room Type
curl -X POST http://localhost:8080/api/room-types \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Deluxe Suite",
    "capacity": 4,
    "price": 299.99,
    "pictureUrl": "https://example.com/deluxe.jpg"
  }'

# Get All Room Types
curl http://localhost:8080/api/room-types

# Get Room Type by ID
curl http://localhost:8080/api/room-types/1

# Update Room Type
curl -X PUT http://localhost:8080/api/room-types/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Premium Suite",
    "capacity": 4,
    "price": 399.99,
    "pictureUrl": "https://example.com/premium.jpg"
  }'

# Delete Room Type
curl -X DELETE http://localhost:8080/api/room-types/1
```

### Room Management
```bash
# Create Room
curl -X POST http://localhost:8080/api/rooms \
  -H "Content-Type: application/json" \
  -d '{
    "roomNumber": "101",
    "hotelId": 1,
    "roomTypeId": 1,
    "status": "available"
  }'

# Get All Rooms
curl http://localhost:8080/api/rooms

# Get Room by ID
curl http://localhost:8080/api/rooms/1

# Update Room Status
curl -X PUT "http://localhost:8080/api/rooms/1/status?status=occupied"

# Get Available Rooms for Hotel
curl "http://localhost:8080/api/rooms/available?hotelId=1"

# Delete Room
curl -X DELETE http://localhost:8080/api/rooms/1
```

### Booking Management
```bash
# Create Booking
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "hotelId": 1,
    "roomId": 1,
    "guestName": "John Doe",
    "checkInDate": "2024-01-15",
    "checkOutDate": "2024-01-17"
  }'

# Get All Bookings
curl http://localhost:8080/api/bookings

# Get Booking by ID
curl http://localhost:8080/api/bookings/1

# Check-in Guest
curl -X PUT http://localhost:8080/api/bookings/1/checkin

# Check-out Guest
curl -X PUT http://localhost:8080/api/bookings/1/checkout

# Cancel Booking
curl -X PUT http://localhost:8080/api/bookings/1/cancel

# Check if Hotel has Active Bookings
curl http://localhost:8080/api/bookings/hotels/1/has-active
```

## Business Rules

### Hotel Deletion
- Hotels can only be deleted if they have no active/future bookings
- The system checks with the booking service before allowing deletion

### Room Status Lifecycle
- **available** → **booked** → **occupied** → **available**
- **available** → **maintenance** → **available**

### Booking States
- **pending**: Booking created, room reserved
- **checked_in**: Guest arrived, room occupied
- **completed**: Guest checked out, booking finished
- **cancelled**: Booking cancelled or no-show

## Database

Each service uses H2 file-based database for persistence:
- Hotel Service: `./data/hotel-service.mv.db`
- RoomType Service: `./data/roomtype-service.mv.db`
- Room Service: `./data/room-service.mv.db`
- Booking Service: `./data/booking-service.mv.db`

H2 Console is available at:
- http://localhost:8081/h2 (Hotel Service)
- http://localhost:8082/h2 (RoomType Service)
- http://localhost:8083/h2 (Room Service)
- http://localhost:8084/h2 (Booking Service)

## Testing

Run tests for all services:
```bash
mvn test
```

Run tests for specific service:
```bash
cd hotel-service
mvn test
```

## Sample Workflow

1. **Create Hotel:**
   ```bash
   curl -X POST http://localhost:8080/api/hotels \
     -H "Content-Type: application/json" \
     -d '{"name": "Test Hotel", "city": "Test City", "address": "123 Test St", "status": "ACTIVE"}'
   ```

2. **Create Room Type:**
   ```bash
   curl -X POST http://localhost:8080/api/room-types \
     -H "Content-Type: application/json" \
     -d '{"name": "Standard", "capacity": 2, "price": 99.99}'
   ```

3. **Create Room:**
   ```bash
   curl -X POST http://localhost:8080/api/rooms \
     -H "Content-Type: application/json" \
     -d '{"roomNumber": "101", "hotelId": 1, "roomTypeId": 1, "status": "available"}'
   ```

4. **Create Booking:**
   ```bash
   curl -X POST http://localhost:8080/api/bookings \
     -H "Content-Type: application/json" \
     -d '{"hotelId": 1, "roomId": 1, "guestName": "John Doe", "checkInDate": "2024-01-15", "checkOutDate": "2024-01-17"}'
   ```

5. **Check-in Guest:**
   ```bash
   curl -X PUT http://localhost:8080/api/bookings/1/checkin
   ```

6. **Check-out Guest:**
   ```bash
   curl -X PUT http://localhost:8080/api/bookings/1/checkout
   ```

## Troubleshooting

- Ensure all services are running before making API calls
- Check service logs for any errors
- Verify H2 database files are created in the `./data` directory
- Use H2 console to inspect database contents