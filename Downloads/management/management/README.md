# 📦 Inventory Management API

A Spring Boot RESTful backend application to manage products and inventory stock levels with validation, exception handling, and H2 database.

---

# 🚀 Features

## 📦 Product Module
- Add new product
- Update product details
- Get product by ID
- Get all products

## 📊 Inventory Module
- Increase stock quantity
- Decrease stock quantity
- View low-stock products (quantity < 5)

---

# ⚙️ Business Rules

- Product price must be greater than 0
- Product name must be unique
- Quantity cannot go below 0

---

# 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Lombok

---

# 📁 Project Structure

com.inventory.management
├── controller
├── service
├── repository
├── entity
├── exception
└── InventoryManagementApplication

---

# 🔗 API Endpoints

## 📦 Product APIs

### ➤ Add Product
POST /api/products

### ➤ Get All Products
GET /api/products

### ➤ Get Product by ID
GET /api/products/{id}

### ➤ Update Product
PUT /api/products/{id}

---

## 📊 Inventory APIs

### ➤ Increase Stock
POST /api/products/{id}/increase?qty=5

### ➤ Decrease Stock
POST /api/products/{id}/decrease?qty=2

### ➤ Low Stock Products
GET /api/products/low-stock

---

# 🧪 Sample Request Body

```json
{
  "name": "Laptop",
  "category": "Electronics",
  "price": 50000,
  "quantity": 10
}spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:inventorydb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=