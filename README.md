
## H2 Database Console
Access the H2 console for the CRUD service:
- URL: http://localhost:8081/h2-console
- JDBC URL: jdbc:h2:mem:productdb
- Username: sa
- Password: (leave empty)

## Technologies Used
- Spring Boot 3.1.5
- Spring Web
- Spring Data JPA
- Spring WebFlux (for WebClient in Orchestrator)
- H2 Database
- Lombok
- Maven

## Project Structure
```
springboot_orchestrator/
├── crud-service/
│   ├── src/main/java/com/example/crud/
│   │   ├── CrudServiceApplication.java
│   │   ├── controller/ProductController.java
│   │   ├── model/Product.java
│   │   ├── repository/ProductRepository.java
│   │   └── service/ProductService.java
│   └── pom.xml
├── orchestrator-service/
│   ├── src/main/java/com/example/orchestrator/
│   │   ├── OrchestratorServiceApplication.java
│   │   ├── client/CrudServiceClient.java
│   │   ├── controller/OrchestratorController.java
│   │   ├── dto/ProductDTO.java
│   │   └── service/OrchestratorService.java
│   └── pom.xml
└── README.md
```
# Spring Boot Microservices - Orchestrator Pattern

This project demonstrates two microservices:
1. **CRUD Service** - A product management service with full CRUD operations
2. **Orchestrator Service** - Orchestrates calls to the CRUD service

## Architecture

```
Client -> Orchestrator Service (Port 8080) -> CRUD Service (Port 8081) -> H2 Database
```

## Services

### CRUD Service (Port 8081)
- Manages Product entities with CRUD operations
- Uses H2 in-memory database
- Endpoints:
  - `GET /api/products` - Get all products
  - `GET /api/products/{id}` - Get product by ID
  - `POST /api/products` - Create new product
  - `PUT /api/products/{id}` - Update product
  - `DELETE /api/products/{id}` - Delete product

### Orchestrator Service (Port 8080)
- Acts as a gateway/orchestrator to the CRUD service
- Uses WebClient to communicate with CRUD service
- Adds additional business logic (e.g., discount calculation)
- Endpoints:
  - `GET /api/orchestrator/products` - Get all products
  - `GET /api/orchestrator/products/{id}` - Get product by ID
  - `POST /api/orchestrator/products` - Create new product
  - `PUT /api/orchestrator/products/{id}` - Update product
  - `DELETE /api/orchestrator/products/{id}` - Delete product
  - `GET /api/orchestrator/products/{id}/discount?discountPercent=20` - Get product with discount

## How to Run

### Step 1: Start the CRUD Service
```bash
cd crud-service
mvnw spring-boot:run
```
The CRUD service will start on port 8081.

### Step 2: Start the Orchestrator Service
```bash
cd orchestrator-service
mvnw spring-boot:run
```
The Orchestrator service will start on port 8080.

## Testing the Services

### 1. Create a Product (via Orchestrator)
```bash
curl -X POST http://localhost:8080/api/orchestrator/products ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Laptop\",\"description\":\"Gaming Laptop\",\"price\":1200.00,\"quantity\":10}"
```

### 2. Get All Products (via Orchestrator)
```bash
curl http://localhost:8080/api/orchestrator/products
```

### 3. Get Product by ID (via Orchestrator)
```bash
curl http://localhost:8080/api/orchestrator/products/1
```

### 4. Update Product (via Orchestrator)
```bash
curl -X PUT http://localhost:8080/api/orchestrator/products/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"name\":\"Laptop\",\"description\":\"Updated Gaming Laptop\",\"price\":1100.00,\"quantity\":15}"
```

### 5. Get Product with Discount (Orchestrator-specific feature)
```bash
curl http://localhost:8080/api/orchestrator/products/1/discount?discountPercent=20
```

### 6. Delete Product (via Orchestrator)
```bash
curl -X DELETE http://localhost:8080/api/orchestrator/products/1
```

### Direct CRUD Service Access (Optional)
You can also directly access the CRUD service:
```bash
curl http://localhost:8081/api/products
```

