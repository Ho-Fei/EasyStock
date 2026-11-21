# EasyStock – Warehouse Inventory Management System

EasyStock is a web-based Warehouse Inventory Management System developed using Spring Boot. It provides an interface for managing products, brands, and warehouse inventory information.

## Features

- Dashboard with inventory overview
- Product creation with server-side validation
- Product listing with database persistence
- Search products by name
- Filter products by brand
- Sort products by name, price, and date added
- Server-side pagination
- Brand management page
- Warehouse information page
- Stock history page

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Application framework |
| Spring MVC | Web controllers |
| Thymeleaf | Server-side HTML templates |
| Spring Data JPA | Database access |
| Hibernate | ORM |
| MySQL 8.4 | Relational database |
| Docker Compose | Database container |
| Bootstrap 5 | Frontend styling |
| Maven | Dependency and build management |

## Prerequisites

Before running EasyStock, install:

- Java Development Kit (JDK) 21
- Docker Desktop
- Git

Maven is included through the Maven Wrapper, so a separate Maven installation is not required.

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/Ho-Fei/EasyStock.git
cd EasyStock
```

### 2. Configure environment variables

Create a `.env` file in the project root directory.

Copy the contents of `.env.example` into `.env` and configure your local database credentials.

Example:

```env
DB_ROOT_PASSWORD=your_root_password
DB_USERNAME=easystock_user
DB_PASSWORD=your_database_password
```

**Important:** Never commit or upload your `.env` file. It contains local database credentials.

### 3. Start the MySQL database

Make sure Docker Desktop is running.

Start the database container:

```bash
docker compose up -d
```

Check that the container is running:

```bash
docker compose ps
```

The MySQL database will be available on port `3306`.

### 4. Run the application

**macOS / Linux:**

```bash
./mvnw spring-boot:run
```

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

### 5. Open the application

Once Spring Boot has started, visit:

[http://localhost:8080](http://localhost:8080)

## Database Information

- Database name: `easystock`
- Database system: MySQL 8.4
- Database port: `3306`
- Database tables: `brands`, `products`

Docker Compose uses a named volume to persist database data between container restarts.

To stop the database container:

```bash
docker compose down
```

To stop the container and delete its stored database volume:

```bash
docker compose down -v
```

**Warning:** The second command permanently deletes the database data stored in the Docker volume.

## Project Structure

```text
EasyStock/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/com/easystock/
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── EasystockApplication.java
│   │   └── resources/
│   │       ├── static/css/
│   │       ├── templates/
│   │       ├── application.properties
│   │       └── data.sql
│   └── test/
├── .env.example
├── .gitignore
├── docker-compose.yml
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Contributors

- Raymond Choy
- Talha Hasan
- Navpreet Kaur

---

**EasyStock – Warehouse Inventory Management System**