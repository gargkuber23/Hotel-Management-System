# 🏨 Hotel Management System

A console-based **Hotel Management System** built with core **Java** and **MySQL**, demonstrating clean **DAO (Data Access Object)** architecture, JDBC connectivity, and CRUD operations for managing guests, rooms, and bookings.

<p align="left">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/JDBC-007396?style=for-the-badge&logo=java&logoColor=white" alt="JDBC"/>
</p>

---

## 📋 Overview

This project simulates the backend workflow of a hotel's front desk — managing guest records, room inventory, and bookings — through a simple command-line interface. It's built to demonstrate solid fundamentals in **Java OOP design**, **JDBC + MySQL integration**, and the **DAO design pattern**, which cleanly separates database logic from business/application logic.

---

## ✨ Features

- 👤 **Guest Management** — Add new guests and view guest details by ID or in bulk
- 🛏️ **Room Management** — Add rooms with type, pricing, and live availability status
- 📅 **Booking Management** — Book a room for a guest with check-in/check-out dates
- 🔍 **Availability Lookup** — Instantly view all currently available rooms
- 🗄️ **Persistent Storage** — All data is stored and retrieved via a MySQL database
- 🧱 **Layered Architecture** — Clear separation between models, DAOs, and the console UI

---

## 🏗️ Architecture

The project follows a classic **3-layer architecture**:

```
┌─────────────────────┐
│   Main.java (UI)     │   → Console menu & user interaction
├─────────────────────┤
│   dao/ (Data Access)  │   → GuestDAO, RoomDAO, BookingDAO
├─────────────────────┤
│   model/ (Entities)   │   → Guest, Room, Booking
├─────────────────────┤
│   util/ (Utilities)   │   → DBConnection (JDBC connection handler)
└─────────────────────┘
              │
              ▼
        MySQL Database
```

### Project Structure
```
hotel-management-system/
├── Main.java
├── dao/
│   ├── GuestDAO.java
│   ├── RoomDAO.java
│   └── BookingDAO.java
├── model/
│   ├── Guest.java
│   ├── Room.java
│   └── Booking.java
├── util/
│   └── DBConnection.java
├── schema.sql
└── data.sql
```

---

## 🗃️ Database Schema

The system uses a relational schema with foreign-key relationships linking bookings to guests and rooms, plus a `Payments` table ready for future billing features.

```sql
CREATE TABLE Guests (
    guest_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    phone VARCHAR(20),
    email VARCHAR(100),
    address TEXT
);

CREATE TABLE Rooms (
    room_id INT AUTO_INCREMENT PRIMARY KEY,
    room_type VARCHAR(50),
    price_per_night DECIMAL(10, 2),
    availability BOOLEAN DEFAULT TRUE
);

CREATE TABLE Bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_id INT,
    room_id INT,
    check_in_date DATE,
    check_out_date DATE,
    total_price DECIMAL(10, 2),
    FOREIGN KEY (guest_id) REFERENCES Guests(guest_id),
    FOREIGN KEY (room_id) REFERENCES Rooms(room_id)
);

CREATE TABLE Payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT,
    amount DECIMAL(10, 2),
    payment_date DATE,
    payment_method VARCHAR(50),
    FOREIGN KEY (booking_id) REFERENCES Bookings(booking_id)
);
```

**Entity Relationships:**
- One `Guest` → many `Bookings`
- One `Room` → many `Bookings`
- One `Booking` → many `Payments`

---

## 🛠️ Tech Stack

| Layer            | Technology            |
|-------------------|------------------------|
| Language          | Java (JDK 8+)          |
| Database          | MySQL                  |
| Connectivity      | JDBC (`mysql-connector-j`) |
| Design Pattern    | DAO (Data Access Object) |
| Interface         | Command-Line (Scanner) |

---

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- MySQL Server
- MySQL Connector/J (JDBC driver) added to the classpath

### 1. Clone the repository
```bash
git clone https://github.com/<your-username>/hotel-management-system.git
cd hotel-management-system
```

### 2. Set up the database
Run the schema script in your MySQL client to create the database and tables:
```bash
mysql -u root -p < schema.sql
```
Optionally, load sample data:
```bash
mysql -u root -p < data.sql
```

### 3. Configure the connection
Update `util/DBConnection.java` with your own MySQL host, port, username, and password:
```java
private static final String URL = "jdbc:mysql://localhost:<port>/hotel_db";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```
> ⚠️ **Note:** Avoid committing real credentials to source control. In a production setup, these should be pulled from environment variables or a config file excluded via `.gitignore`.

### 4. Compile and run
```bash
javac -cp .:mysql-connector-j-<version>.jar Main.java dao/*.java model/*.java util/*.java
java -cp .:mysql-connector-j-<version>.jar Main
```

---

## 🖥️ Usage

Once running, the app presents a simple menu-driven interface:

```
Hotel Management System
1. Add Guest
2. View Guest
3. Add Room
4. Book Room
5. View All Available Rooms
6. View All Guests
7. Exit
Enter your choice:
```

Simply enter the number corresponding to the action you want to perform, and follow the prompts.

---

## 🔮 Future Improvements

- [ ] Dynamic total price calculation based on room rate × length of stay
- [ ] Update/Delete options exposed in the CLI (DAO methods already exist)
- [ ] Payments module integration with the `Payments` table
- [ ] Input validation and improved error handling for user input
- [ ] Externalize DB credentials via a `.env` or `config.properties` file
- [ ] Migrate from CLI to a GUI (JavaFX/Swing) or REST API (Spring Boot)
- [ ] Unit tests for DAO layer using JUnit + Mockito

---

## 📄 License

This project is open source and available for learning and portfolio purposes.

---

## 👨‍💻 Author

Built as a demonstration of Java, JDBC, and MySQL fundamentals with clean, layered architecture.
