# 🎲 Board Game Shop Management System

> A Java desktop application for managing a board-game shop — customers, bookings, tables, play sessions, games, employees and payments — backed by a MySQL database via Hibernate ORM.

![Java](https://img.shields.io/badge/Java-23-007396?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-6.5-59666C?style=flat-square&logo=hibernate&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?style=flat-square&logo=mysql&logoColor=white)

`Academic Project` · **Role:** Java Developer & Database Designer

---

## 📖 About
A management system for a board-game café/shop. It stores and manages the shop's core
records and relationships using an object-relational mapping (Hibernate) on top of MySQL.

## 🧩 Domain Model (Entities)
- **BoardGame** — games available in the shop
- **GameTable** — physical tables customers can book
- **Customer** — customer records
- **Employee** — staff records
- **Booking** — a customer's reservation
- **PlaySession** — an actual play session at a table
- **Payment** — payments for sessions/bookings

## 🧰 Tech Stack
- **Language:** Java 23
- **Build:** Maven
- **ORM:** Hibernate 6.5
- **Database:** MySQL 8 (JDBC — mysql-connector-java 8.0.33)

## 🗂️ Project Structure
```
BoardGames_project/
├── pom.xml
├── db.properties.example       # template for DB credentials
├── src/
│   └── model/                  # entities + HibernateConnection + Run (main)
│       ├── BoardGame.java  Booking.java  Customer.java  Employee.java
│       ├── GameTable.java  PlaySession.java  Payment.java
│       ├── HibernateConnection.java
│       └── Run.java
└── (target/ is build output — ignored by git)
```

## 🚀 How to Run
1. Create the database in MySQL:
   ```sql
   CREATE DATABASE Projec_Game CHARACTER SET utf8mb4;
   ```
   > Hibernate is set to `hbm2ddl.auto = update`, so it creates/updates the tables automatically on first run.
2. Copy `db.properties.example` → `db.properties` and set your own values:
   ```properties
   db.url=jdbc:mysql://localhost:3306/Projec_Game?characterEncoding=UTF-8
   db.user=root
   db.password=YOUR_PASSWORD
   ```
   > ⚠️ `db.properties` is git-ignored, so your real password is never uploaded.
3. Build and run with Maven:
   ```bash
   mvn clean compile
   mvn exec:java -Dexec.mainClass=model.Run
   ```

## 🔐 Security Note
Database credentials are **not** stored in the source code — they are loaded at runtime
from `db.properties`, which is excluded from version control via `.gitignore`.

## 👤 Author
Jantakan Sutthison — jsutthison@gmail.com
