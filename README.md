# Order Management System (OMS)

A backend REST API application built using Java and Spring Boot to manage product information through CRUD operations.

## Features

- Create a product
- Retrieve all products
- Retrieve a product by ID
- Update product details
- Delete a product
- Validate incoming request data
- Handle product-not-found exceptions
- Separate request and response DTOs

## Technology Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Git and GitHub
- Postman

## Application Architecture

The application follows a layered architecture:

```text
Client (Postman)
      |
      v
ProductController
      |
      v
ProductService
      |
      v
ProductRepository
      |
      v
MySQL Database
```

### Project Structure

```text
src/main/java/com/oms/order_management_system/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── service/
└── OrderManagementSystemApplication.java

src/main/resources/
└── application.yaml
```

## REST API Endpoints

Base URL: `http://localhost:8080/api/products`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

## Database Configuration

1. Create a MySQL database named `oms_db`.
2. Configure the following environment variables:

```text
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
```

3. The application reads these variables through `application.yaml`.

Never commit actual database credentials to GitHub.

## Run the Application

Make sure Java 17, Maven, and MySQL are installed.

From the project root, run:

```bash
mvn spring-boot:run
```

The application starts on:

```text
http://localhost:8080
```

## API Testing

The REST endpoints can be tested using Postman.

Example POST request:

`POST http://localhost:8080/api/products`

```json
{
  "name": "Laptop",
  "price": 55000,
  "stock": 10
}
```

## Project Status

Core product CRUD operations, DTO mapping, request validation, and global exception handling have been implemented and tested.

Further enhancements will include authentication, authorization, and additional backend features.