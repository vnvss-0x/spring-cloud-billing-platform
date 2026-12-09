# E-Commerce Microservices Platform

A Spring Boot, Spring Cloud, and Angular microservices application for managing customers, product inventory, and customer billing, backed by centralized configuration, service discovery, and an API Gateway.

## Architecture

```mermaid
flowchart LR
    Angular["Angular Client (4200)"] --> Gateway["Gateway Service (8888)"]
    Gateway -->|lb://customer-service| Customer["Customer Service (8081)"]
    Gateway -->|lb://inventory-service| Inventory["Inventory Service (8082)"]
    Gateway -->|lb://billing-service| Billing["Billing Service (8083)"]
    Billing -->|OpenFeign| Customer
    Billing -->|OpenFeign| Inventory
    Customer -.->|Register & Discover| Eureka["Discovery Service (8761)"]
    Inventory -.->|Register & Discover| Eureka
    Billing -.->|Register & Discover| Eureka
    Gateway -.->|Dynamic Routes| Eureka
    Config["Config Service (9999)"] -.->|Register| Eureka
    Customer -->|Fetch Config| Config
    Inventory -->|Fetch Config| Config
    Billing -->|Fetch Config| Config
    Config -->|Read| ConfigRepo["config-repo"]
```

### Billing Request Flow

```mermaid
sequenceDiagram
    participant UI as Angular Client (4200)
    participant G as Gateway (8888)
    participant B as Billing Service (8083)
    participant CS as Customer Service (8081)
    participant IS as Inventory Service (8082)

    UI->>G: GET /billing-service/bills/{id}
    G->>B: Forward request
    B->>CS: GET /api/customers/{customerId}
    CS-->>B: Customer details
    loop For each ProductItem
        B->>IS: GET /api/products/{productId}
        IS-->>B: Product details
    end
    B-->>G: Hydrated Bill JSON
    G-->>UI: 200 OK
```

## Services Overview

| Module | Port | Description |
| :--- | :--- | :--- |
| `discovery-service` | `8761` | Netflix Eureka server for service registration and discovery |
| `config-service` | `9999` | Spring Cloud Config server serving properties from `config-repo` |
| `gateway-service` | `8888` | Spring Cloud Gateway with dynamic Eureka route discovery and CORS |
| `customer-service` | `8081` | Customer CRUD API exposed via Spring Data REST + H2 database |
| `inventory-service` | `8082` | Product inventory CRUD API exposed via Spring Data REST + H2 database |
| `billing-service` | `8083` | Billing & invoice aggregation using OpenFeign clients |
| `ecom-web-app` | `4200` | Angular 18 standalone frontend consuming the Gateway APIs |

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.3.5, Spring Cloud 2023.0.3 (Eureka, Config, Gateway, OpenFeign), Spring Data JPA & REST, H2, Lombok, Maven
- **Frontend:** Angular 18, TypeScript, Bootstrap 5, RxJS

## Key Endpoints

### Direct Service Endpoints
- **Eureka Dashboard:** `http://localhost:8761`
- **Config Server:** `http://localhost:9999/{service-name}/{profile}` (e.g., `/customer-service/dev`)
- **Customers (Data REST):** `http://localhost:8081/api/customers` (projections: `?projection=all`, `?projection=email`)
- **Customer Config Test:** `http://localhost:8081/testConfig1`, `http://localhost:8081/testConfig2`
- **Products (Data REST):** `http://localhost:8082/api/products`
- **Bills:** `http://localhost:8083/bills/{id}` and `http://localhost:8083/api/bills`

### Via API Gateway (`8888`)
- `http://localhost:8888/customer-service/api/customers`
- `http://localhost:8888/inventory-service/api/products`
- `http://localhost:8888/billing-service/api/bills`
- `http://localhost:8888/billing-service/bills/1`

## Getting Started

### 1. Backend Services
Start the services in the following order so discovery and centralized configuration are available before business services boot:

1. **Discovery Service** (`8761`)
2. **Config Service** (`9999`) — configured with the `native` profile pointing to `./config-repo`
3. **Customer Service** (`8081`) and **Inventory Service** (`8082`)
4. **Billing Service** (`8083`)
5. **Gateway Service** (`8888`)

```bash
# Build all Maven modules
mvn clean install -DskipTests

# Run each service from its module directory
mvn spring-boot:run
```

### 2. Angular Frontend (`ecom-web-app`)

```bash
cd ecom-web-app
npm install
npm start
```

The Angular client runs at `http://localhost:4200` and communicates with all microservices through the Gateway at `http://localhost:8888`.

## Frontend Screenshots

### Customers
![Customers View](docs/screenshots/customers.png)

### Inventory Products
![Products View](docs/screenshots/products.png)

### Bills
![Bills View](docs/screenshots/bills.png)

### Bill Details
![Bill Details View](docs/screenshots/bill-details.png)
