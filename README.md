# ✈️ TravelEase – Travel Booking Management System

**TravelEase** is a web-based travel booking management system developed as a BCA final-year project. It provides users with a simple and convenient platform to explore travel destinations, select holiday packages, manage bookings, and complete simulated payments.

The application is built using Java, Spring Boot, Thymeleaf, Spring Data JPA, and MySQL.

---

## 🌍 Project Overview

TravelEase aims to simplify the travel booking process by providing an easy-to-use platform where users can:

- Register and securely log in.
- Explore popular travel destinations.
- Browse different holiday packages.
- Select travel dates and number of travellers.
- Calculate booking prices automatically.
- View booking confirmations.
- Make simulated online payments.
- View payment receipts.
- Access their booking history.
- Cancel eligible bookings.

---

## ✨ Features

### 1. User Authentication
- User registration and login.
- Secure password encryption using BCrypt.
- Authentication and authorization using Spring Security.

### 2. Travel Packages
- Honeymoon Special.
- Family Vacation.
- Adventure Tours.
- Package-specific pricing and duration.
- Automatic booking price calculation.

### 3. Destination Selection
- Multiple Indian travel destinations.
- Destination-specific images.
- Destination selection during booking.

### 4. Booking Management
- Book travel packages.
- Select travel dates and number of travellers.
- Input validation.
- Booking confirmation.
- Personal booking history.
- Booking cancellation.

### 5. Simulated Payment System
- Demo Card payment.
- UPI Demo payment.
- Net Banking Demo payment.
- Transaction reference generation.
- Payment confirmation and receipt.

**Note:** The payment system is simulated for educational and demonstration purposes. It does not process real payments or connect to an actual payment gateway.

### 6. User Dashboard
- Personalized welcome section.
- Quick access to important features.
- Popular destinations.
- Booking history.

### 7. User Interface
- Modern and responsive design.
- Glassmorphism-inspired UI elements.
- Scenic travel backgrounds.
- HTML, CSS, and JavaScript.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Spring MVC | Web application architecture |
| Thymeleaf | Dynamic HTML rendering |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Database |
| Spring Security | Authentication and security |
| HTML5 | Frontend structure |
| CSS3 | Styling and responsive design |
| JavaScript | Frontend interactions |
| Maven | Dependency management |

---

## 📂 Project Structure

```text
travelease/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/travelease/
│   │   │       ├── config/
│   │   │       ├── controller/
│   │   │       ├── entity/
│   │   │       ├── form/
│   │   │       ├── repository/
│   │   │       └── service/
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── images/
│   │       │   └── js/
│   │       │
│   │       ├── templates/
│   │       └── application.properties
│   │
│   └── test/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
├── .gitignore
└── README.md
```

---

## ⚙️ Installation and Setup

Follow these steps to run TravelEase on your local computer.

### Prerequisites

Make sure you have installed:

- Java JDK 21
- MySQL Server
- Visual Studio Code (or another Java IDE)
- Git

### Step 1: Clone the Repository

Open PowerShell or the VS Code terminal and run:

```bash
git clone https://github.com/kushagra-code45/TravelEase.git
```

Navigate into the project:

```bash
cd TravelEase
```

### Step 2: Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE travelease_db;
```

### Step 3: Configure Database Credentials

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL username and database connection.

The application uses an environment variable for the database password:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/travelease_db
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
```

Set your own MySQL password in PowerShell:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Replace `YOUR_MYSQL_PASSWORD` with your actual local MySQL password.

**Important:** Never upload database passwords or other private credentials to GitHub.

### Step 4: Run the Application

From the project root directory, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Wait until Spring Boot starts successfully.

### Step 5: Open TravelEase

Open your browser and visit:

```text
http://localhost:8080
```

You can now register an account and explore the application.

---

## 🔐 Security

- Passwords are encrypted using BCrypt.
- Spring Security manages user authentication.
- User-specific booking access is implemented.
- Database credentials are configured using environment variables.
- Payment functionality is simulated and does not collect real payment credentials.

---

## 🚀 Future Enhancements

The following features can be considered for future development:

- Admin dashboard and management panel.
- Real payment gateway integration.
- Email notifications for bookings.
- Advanced search and filtering.
- Booking analytics and reports.
- Deployment to a cloud hosting platform.

---

## 🎓 Academic Information

**Project Name:** TravelEase – Travel Booking Management System

**Project Type:** BCA Final-Year Project

**Programming Language:** Java 21

**Framework:** Spring Boot

**Database:** MySQL

**Developer:** Kushagra

---

## 🔗 Project Repository

GitHub: https://github.com/kushagra-code45/TravelEase

---

## 📄 License

This project is developed for educational and academic purposes as part of a Bachelor of Computer Applications (BCA) final-year project.