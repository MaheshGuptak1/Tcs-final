# Eclipse Setup Guide for Hotel Management System

## Prerequisites

1. **Eclipse IDE** (Latest version recommended)
2. **Java 17+** installed and configured
3. **Maven** installed and configured
4. **Spring Tools 4** plugin for Eclipse (STS)

## Step 1: Install Required Eclipse Plugins

### Install Spring Tools 4 (STS)
1. Open Eclipse
2. Go to **Help** → **Eclipse Marketplace**
3. Search for "Spring Tools 4"
4. Click **Install** and follow the installation wizard
5. Restart Eclipse after installation

### Install Maven Integration (if not already installed)
1. Go to **Help** → **Eclipse Marketplace**
2. Search for "Maven Integration for Eclipse"
3. Install the latest version
4. Restart Eclipse

## Step 2: Import the Project

### Method 1: Import as Maven Project
1. **File** → **Import**
2. Select **Maven** → **Existing Maven Projects**
3. Click **Next**
4. Browse to your project folder: `C:\Users\91630\Desktop\Tcs Final project\Front end`
5. Eclipse should detect the parent `pom.xml`
6. Select all modules:
   - `hotel-microservices` (parent)
   - `gateway`
   - `hotel-service`
   - `roomtype-service`
   - `room-service`
   - `booking-service`
7. Click **Finish**

### Method 2: Import as General Project
1. **File** → **Import**
2. Select **General** → **Existing Projects into Workspace**
3. Click **Next**
4. Browse to your project folder
5. Select all projects
6. Click **Finish**

## Step 3: Configure Java Build Path

### For each service module:
1. Right-click on the project (e.g., `hotel-service`)
2. Select **Properties**
3. Go to **Java Build Path**
4. Click **Libraries** tab
5. Ensure **Modulepath** has:
   - JRE System Library (JavaSE-17)
   - Maven Dependencies
6. Click **Apply and Close**

## Step 4: Configure Maven

### Update Maven Settings
1. Go to **Window** → **Preferences**
2. Navigate to **Maven** → **Installations**
3. Add your Maven installation path
4. Go to **Maven** → **User Settings**
5. Set your Maven settings.xml path

### Refresh Maven Projects
1. Right-click on the parent project (`hotel-microservices`)
2. Select **Maven** → **Reload Projects**
3. Wait for Maven to download dependencies

## Step 5: Run Configuration

### Create Run Configurations for Each Service

#### For Hotel Service:
1. Right-click on `hotel-service` project
2. Select **Run As** → **Run Configurations**
3. Double-click **Java Application**
4. Name: "Hotel Service"
5. Main class: `com.example.hotel.HotelServiceApplication`
6. Project: `hotel-service`
7. Click **Run**

#### For RoomType Service:
1. Right-click on `roomtype-service` project
2. Select **Run As** → **Run Configurations**
3. Double-click **Java Application**
4. Name: "RoomType Service"
5. Main class: `com.example.roomtype.RoomTypeServiceApplication`
6. Project: `roomtype-service`
7. Click **Run**

#### For Room Service:
1. Right-click on `room-service` project
2. Select **Run As** → **Run Configurations**
3. Double-click **Java Application**
4. Name: "Room Service"
5. Main class: `com.example.room.RoomServiceApplication`
6. Project: `room-service`
7. Click **Run**

#### For Booking Service:
1. Right-click on `booking-service` project
2. Select **Run As** → **Run Configurations**
3. Double-click **Java Application**
4. Name: "Booking Service"
5. Main class: `com.example.booking.BookingServiceApplication`
6. Project: `booking-service`
7. Click **Run**

#### For API Gateway:
1. Right-click on `gateway` project
2. Select **Run As** → **Run Configurations**
3. Double-click **Java Application**
4. Name: "API Gateway"
5. Main class: `com.example.gateway.GatewayApplication`
6. Project: `gateway`
7. Click **Run**

## Step 6: Verify Project Structure

Your Eclipse workspace should show:
```
hotel-microservices/
├── gateway/
├── hotel-service/
├── roomtype-service/
├── room-service/
├── booking-service/
└── pom.xml
```

## Step 7: Build the Project

### Build All Services
1. Right-click on parent project (`hotel-microservices`)
2. Select **Run As** → **Maven build**
3. Goals: `clean install`
4. Click **Run**

### Build Individual Service
1. Right-click on any service project
2. Select **Run As** → **Maven build**
3. Goals: `clean install`
4. Click **Run**

## Step 8: Start Services in Order

**Important:** Start services in this order to avoid connection errors:

1. **Hotel Service** (Port 8081)
2. **RoomType Service** (Port 8082)
3. **Room Service** (Port 8083)
4. **Booking Service** (Port 8084)
5. **API Gateway** (Port 8080)

## Step 9: Verify Services are Running

Check the Eclipse Console for each service:
- Look for "Started [ServiceName]Application in X.XXX seconds"
- No error messages should appear

## Step 10: Access Swagger UI

Once all services are running, access Swagger UI:

- **Hotel Service**: http://localhost:8081/swagger-ui.html
- **RoomType Service**: http://localhost:8082/swagger-ui.html
- **Room Service**: http://localhost:8083/swagger-ui.html
- **Booking Service**: http://localhost:8084/swagger-ui.html

## Troubleshooting

### Common Issues:

1. **Maven Dependencies Not Found**
   - Right-click project → **Maven** → **Reload Projects**
   - Check internet connection
   - Verify Maven settings

2. **Java Version Issues**
   - Ensure Java 17+ is installed
   - Set JAVA_HOME environment variable
   - Update Eclipse JRE settings

3. **Port Already in Use**
   - Stop other applications using ports 8080-8084
   - Or change ports in application.yml files

4. **Service Won't Start**
   - Check console for error messages
   - Verify all dependencies are downloaded
   - Ensure H2 database files can be created

5. **Swagger UI Not Loading**
   - Ensure service is running
   - Check if port is correct
   - Verify springdoc dependency is included

### Eclipse Workspace Settings:
- **Window** → **Preferences** → **Java** → **Installed JREs**
- **Window** → **Preferences** → **Maven** → **User Settings**
- **Window** → **Preferences** → **General** → **Workspace** → **Text file encoding** → Set to UTF-8

## Next Steps

After successful setup:
1. Test each service using Swagger UI
2. Create sample data using the APIs
3. Test the complete workflow
4. Explore the code structure
5. Run unit tests

## Useful Eclipse Shortcuts

- **Ctrl+Shift+O**: Organize imports
- **Ctrl+Shift+F**: Format code
- **Ctrl+Space**: Content assist
- **F11**: Debug last launched
- **Ctrl+F11**: Run last launched
- **Alt+Shift+X, J**: Run as Java Application
- **Alt+Shift+X, M**: Run as Maven build