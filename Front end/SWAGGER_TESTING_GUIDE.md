# Swagger Testing Guide for Hotel Management System

## Overview

This guide explains how to test the Hotel Management System APIs using Swagger UI. Each microservice has its own Swagger interface for testing.

## Accessing Swagger UI

### Service URLs:
- **Hotel Service**: http://localhost:8081/swagger-ui.html
- **RoomType Service**: http://localhost:8082/swagger-ui.html
- **Room Service**: http://localhost:8083/swagger-ui.html
- **Booking Service**: http://localhost:8084/swagger-ui.html

## Step-by-Step Testing Workflow

### 1. Start All Services
Ensure all services are running in Eclipse:
1. Hotel Service (Port 8081)
2. RoomType Service (Port 8082)
3. Room Service (Port 8083)
4. Booking Service (Port 8084)
5. API Gateway (Port 8080)

### 2. Test Hotel Service

#### Access Swagger UI:
1. Open browser: http://localhost:8081/swagger-ui.html
2. You'll see the Hotel Service API documentation

#### Create a Hotel:
1. Click on **POST /api/hotels**
2. Click **Try it out**
3. Replace the example JSON with:
```json
{
  "name": "Grand Hotel",
  "city": "New York",
  "address": "123 Main Street",
  "status": "ACTIVE"
}
```
4. Click **Execute**
5. Note the response with the created hotel ID

#### Get All Hotels:
1. Click on **GET /api/hotels**
2. Click **Try it out**
3. Click **Execute**
4. View the list of hotels

#### Get Hotel by ID:
1. Click on **GET /api/hotels/{id}**
2. Click **Try it out**
3. Enter the hotel ID from step 1
4. Click **Execute**

#### Update Hotel:
1. Click on **PUT /api/hotels/{id}**
2. Click **Try it out**
3. Enter the hotel ID
4. Update the JSON with new values
5. Click **Execute**

### 3. Test RoomType Service

#### Access Swagger UI:
1. Open browser: http://localhost:8082/swagger-ui.html

#### Create a Room Type:
1. Click on **POST /api/room-types**
2. Click **Try it out**
3. Use this JSON:
```json
{
  "name": "Deluxe Suite",
  "capacity": 4,
  "price": 299.99,
  "pictureUrl": "https://example.com/deluxe.jpg"
}
```
4. Click **Execute**
5. Note the room type ID

#### Create Another Room Type:
```json
{
  "name": "Standard Room",
  "capacity": 2,
  "price": 99.99,
  "pictureUrl": "https://example.com/standard.jpg"
}
```

### 4. Test Room Service

#### Access Swagger UI:
1. Open browser: http://localhost:8083/swagger-ui.html

#### Create Rooms:
1. Click on **POST /api/rooms**
2. Click **Try it out**
3. Create multiple rooms:
```json
{
  "roomNumber": "101",
  "hotelId": 1,
  "roomTypeId": 1,
  "status": "available"
}
```

```json
{
  "roomNumber": "102",
  "hotelId": 1,
  "roomTypeId": 2,
  "status": "available"
}
```

#### Get Available Rooms:
1. Click on **GET /api/rooms/available**
2. Click **Try it out**
3. Enter hotelId: 1
4. Click **Execute**

#### Update Room Status:
1. Click on **PUT /api/rooms/{id}/status**
2. Click **Try it out**
3. Enter room ID and status: "occupied"
4. Click **Execute**

### 5. Test Booking Service

#### Access Swagger UI:
1. Open browser: http://localhost:8084/swagger-ui.html

#### Create a Booking:
1. Click on **POST /api/bookings**
2. Click **Try it out**
3. Use this JSON:
```json
{
  "hotelId": 1,
  "roomId": 1,
  "guestName": "John Doe",
  "checkInDate": "2024-01-15",
  "checkOutDate": "2024-01-17"
}
```
4. Click **Execute**
5. Note the booking ID

#### Check-in Guest:
1. Click on **PUT /api/bookings/{id}/checkin**
2. Click **Try it out**
3. Enter the booking ID
4. Click **Execute**
5. Status should change to "checked_in"

#### Check-out Guest:
1. Click on **PUT /api/bookings/{id}/checkout**
2. Click **Try it out**
3. Enter the booking ID
4. Click **Execute**
5. Status should change to "completed"

### 6. Test Hotel Deletion Rule

#### Create Another Booking:
1. Create a new booking with future dates
2. Note the booking ID

#### Try to Delete Hotel:
1. Go back to Hotel Service Swagger UI
2. Click on **DELETE /api/hotels/{id}**
3. Click **Try it out**
4. Enter hotel ID: 1
5. Click **Execute**
6. Should return 409 Conflict (hotel has active bookings)

#### Cancel the Booking:
1. Go to Booking Service Swagger UI
2. Click on **PUT /api/bookings/{id}/cancel**
3. Enter the booking ID
4. Click **Execute**

#### Try Hotel Deletion Again:
1. Go back to Hotel Service
2. Try DELETE again
3. Should return 204 No Content (successful deletion)

## Complete Test Scenario

### Scenario: Complete Hotel Booking Workflow

1. **Create Hotel** (Hotel Service)
   - Name: "Test Hotel"
   - City: "Test City"
   - Address: "123 Test St"
   - Status: "ACTIVE"

2. **Create Room Types** (RoomType Service)
   - Standard Room (2 capacity, $99.99)
   - Deluxe Suite (4 capacity, $299.99)

3. **Create Rooms** (Room Service)
   - Room 101 (Standard)
   - Room 102 (Deluxe)

4. **Create Booking** (Booking Service)
   - Guest: "Jane Smith"
   - Room: 101
   - Check-in: Tomorrow
   - Check-out: Day after tomorrow

5. **Check-in Guest** (Booking Service)
   - Update booking status to "checked_in"

6. **Update Room Status** (Room Service)
   - Change room 101 status to "occupied"

7. **Check-out Guest** (Booking Service)
   - Update booking status to "completed"

8. **Update Room Status** (Room Service)
   - Change room 101 status back to "available"

## API Response Codes

### Success Codes:
- **200 OK**: Successful GET, PUT operations
- **201 Created**: Successful POST operations
- **204 No Content**: Successful DELETE operations

### Error Codes:
- **400 Bad Request**: Invalid input data
- **404 Not Found**: Resource not found
- **409 Conflict**: Business rule violation (e.g., deleting hotel with active bookings)

## Testing Tips

### 1. Use Realistic Data:
- Use proper date formats (YYYY-MM-DD)
- Ensure hotel IDs exist before creating rooms
- Ensure room type IDs exist before creating rooms

### 2. Test Business Rules:
- Try to delete hotel with active bookings
- Try to check-in a completed booking
- Try to check-out a pending booking

### 3. Verify Data Persistence:
- Create data in one service
- Check if it appears in related services
- Restart services and verify data persists

### 4. Test Error Scenarios:
- Send invalid JSON
- Use non-existent IDs
- Test validation rules

## Troubleshooting

### Swagger UI Not Loading:
1. Check if service is running
2. Verify port number
3. Check Eclipse console for errors

### API Calls Failing:
1. Check request format
2. Verify required fields
3. Check business rules
4. Look at Eclipse console for error messages

### Data Not Persisting:
1. Check H2 database files in ./data directory
2. Verify H2 console access
3. Check application.yml configuration

## H2 Database Console

Access H2 console for each service:
- **Hotel Service**: http://localhost:8081/h2
- **RoomType Service**: http://localhost:8082/h2
- **Room Service**: http://localhost:8083/h2
- **Booking Service**: http://localhost:8084/h2

**JDBC URL**: `jdbc:h2:file:./data/[service-name]`
**Username**: `sa`
**Password**: (leave empty)

## Next Steps

After testing with Swagger:
1. Try the complete workflow
2. Test error scenarios
3. Verify data persistence
4. Explore the code structure
5. Run unit tests in Eclipse