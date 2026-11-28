# EasyStock – Warehouse Inventory Management System

EasyStock is a web-based Warehouse Inventory Management System developed using Spring Boot. It provides an interface for managing products, brands, and warehouse inventory information. The application also includes user authentication, role-based access control, and administrative functionality to help secure inventory operations.

## Features

### Deliverable 1 – Warehouse Management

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

### Deliverable 2 – Authentication and Authorization

- User registration
- User login and logout
- Password encryption using BCrypt
- Spring Security authentication
- Role-based access control
- Three user roles: ADMIN, STAFF, and VIEWER
- Protected application routes and features
- Custom login error messages
- Admin dashboard for managing users and products
- Admin functionality for editing and deleting products
- Admin functionality for managing user roles
- Public access to the dashboard, login, and registration pages

### User Roles

| Role | Permissions |
|---|---|
| ADMIN | Full administrative access, including user management, product management, and brand management. |
| STAFF | Access to operational product and brand functionality, including adding products. |
| VIEWER | Read-only access to product listings. |

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | Application framework |
| Spring MVC | Web controllers |
| Spring Security | Authentication and authorization |
| Thymeleaf | Server-side HTML templates |
| Spring Data JPA | Database access |
| Hibernate | Object-relational mapping |
| MySQL 8.4 | Relational database |
| Docker Compose | Database container |
| Bootstrap 5 | Frontend styling |
| Maven | Dependency and build management |
| BCrypt | Password hashing |

## Prerequisites

Before running EasyStock, install:

- Java Development Kit (JDK) 21
- Docker Desktop
- Git

Maven is included through the Maven Wrapper, so a separate Maven installation is not required.

## Getting Started

Follow these steps to download, configure, and run EasyStock locally.

### 1. Clone the Repository

Open a terminal and run:

```bash
git clone https://github.com/Ho-Fei/EasyStock.git
cd EasyStock
```

### 2. Configure Environment Variables

Create a `.env` file in the project root directory.

Copy the contents of `.env.example` into `.env` and configure your local database credentials.

Example:

```env
DB_ROOT_PASSWORD=your_root_password
DB_USERNAME=easystock_user
DB_PASSWORD=your_database_password
```

**Important:** Never commit or upload your `.env` file. It contains local database credentials.

### 3. Start the MySQL Database

Make sure Docker Desktop is running.

From the project root, start the database container:

```bash
docker compose up -d
```

Check that the container is running:

```bash
docker compose ps
```

The MySQL database will be available on port `3306`.

Docker Compose manages the database container and its persistent storage.

### 4. Run the Spring Boot Application

Once the database is running, start the application.

**macOS / Linux:**

```bash
./mvnw spring-boot:run
```

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

Wait for Spring Boot to finish starting successfully.

### 5. Open the Application

Once Spring Boot has started, visit:

[http://localhost:8080](http://localhost:8080)

The dashboard should now be accessible.

### 6. Register an Account

To use the application:

1. Open the registration page.
2. Create an account using your name, email, and password.
3. Submit the registration form.
4. Log in using your registered credentials.

Newly registered users receive the `VIEWER` role by default.

An administrator can change user roles through the Admin Panel.

## Database Information

| Property | Value |
|---|---|
| Database name | `easystock` |
| Database system | MySQL 8.4 |
| Database port | `3306` |
| Database container | Docker Compose |
| Main tables | `brands`, `products`, `users` |

Docker Compose uses a named volume to persist database data between container restarts.

### Stopping the Database

To stop the database container:

```bash
docker compose down
```

### Removing the Database and Stored Data

To stop the container and delete its stored database volume:

```bash
docker compose down -v
```

**Warning:** The second command permanently deletes the database data stored in the Docker volume.

## Testing

To run the project's automated tests, execute:

```bash
./mvnw clean test
```

The command cleans the previous build, compiles the project, and executes the available tests.

A successful build should finish with:

```text
BUILD SUCCESS
```

## Project Structure

```text
EasyStock/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/com/easystock/
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── EasystockApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── css/
│   │       ├── templates/
│   │       │   └── fragments/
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

### Main Project Components

- **config:** Application configuration, including Spring Security settings.
- **controller:** Handles HTTP requests and application navigation.
- **model:** Contains database entities such as products, brands, and users.
- **repository:** Provides database access through Spring Data JPA.
- **service:** Contains application business logic.
- **templates:** Thymeleaf pages for the dashboard, products, authentication, and administration.
- **static:** CSS and other frontend resources.

## GitHub Repository

[EasyStock – GitHub Repository](https://github.com/Ho-Fei/EasyStock.git)

---

# Team Contributions and Work Distribution

## Deliverable 1 – Core Warehouse System

| Team Member | Role | Contributions |
|---|---|---|
| **Raymond Choy** | Backend and Database Integration | Spring Boot application structure, MySQL configuration, JPA entity and repository integration, product persistence, and backend/database debugging. |
| **Talha Hasan** | Product Functionality | Product and brand management, product CRUD functionality, filtering, sorting, and pagination. |
| **Navpreet Kaur** | Frontend Development | Dashboard, Thymeleaf templates, navigation, Bootstrap styling, and page layouts. |

## Deliverable 2 – Authentication and Authorization

| Team Member | Role | Contributions |
|---|---|---|
| **Raymond Choy** | Security Architecture and Authentication | Spring Security configuration, authentication provider, BCrypt password encryption, custom `UserDetails` implementation, login authentication, access-control rules, and securing application endpoints. |
| **Talha Hasan** | User and Role Management | User repository, role implementation, registration processing, user persistence, and backend user-management functionality. |
| **Navpreet Kaur** | Authentication UI and Admin Interface | Login and registration pages, admin dashboard interface, role-management forms, navigation updates, and interface testing. |

## Shared Responsibilities

All three team members collaborated on:

- Project planning and requirement analysis.
- Integration of frontend and backend components.
- Application testing and debugging.
- Git and GitHub version control.
- Reviewing and improving the overall application.

---

**EasyStock – Warehouse Inventory Management System**
