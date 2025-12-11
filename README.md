# 🚀 Spring Boot Microservices Architecture

This project is a complete **Spring Boot Microservices** ecosystem demonstrating real-world communication between services using **Feign Client**, centralized discovery with **Eureka**, and request routing using an **API Gateway**.

---

## 📦 Microservices Included

### 1️⃣ **User-Service**
- CRUD operations for users  
- Stores and manages user information  
- Exposes REST APIs  
- Uses JPA + MySQL  

### 2️⃣ **Product-Service**
- CRUD operations for products  
- Manages product catalog  
- Exposes REST APIs  
- Uses JPA + MySQL  

### 3️⃣ **Order-Service**
- Creates orders by communicating with:
  - **User-Service** (fetch user details)
  - **Product-Service** (fetch product details)
- Uses **Feign Client** for inter-service communication  
- Validates user & product before placing order  

---

## 🧩 Supporting Services

### 📍 **Eureka Server**
- Service registry  
- All microservices register themselves  
- Enables load balancing & service discovery  

### 🔀 **API Gateway**
- Single entry point for all microservices  
- Routes requests to respective services  
- Provides centralized access control  

---

## 🛠️ Tech Stack

- **Spring Boot**
- **Spring Cloud Netflix**
- **Spring Data JPA**
- **MySQL**
- **Feign Client**
- **Eureka Server**
- **API Gateway**
- **Lombok**
- **Maven**

---

## 🔗 Microservices Architecture Flow

1. **Client** → sends request to **API Gateway**  
2. Gateway routes to appropriate service  
3. Services discover each other using **Eureka**  
4. **Order-Service** calls User/Product using **Feign**  
5. Responses are aggregated and returned  
