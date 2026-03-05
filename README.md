# Parking Management System (Core Java)

A beginner-friendly **console-based** Java application demonstrating basic
OOP concepts and JDBC connectivity to a MySQL database. The system handles
vehicle entries, automatic slot allocation, exits with fee calculation, and
status display.

## 📁 Project Structure
```
ParkingManagement/
├─ src/main/java/com/parking/model
│  ├ Vehicle.java
│  └ ParkingSlot.java
├─ src/main/java/com/parking/service
│  └ ParkingService.java
├─ src/main/java/com/parking/util
│  └ DBConnection.java
└─ src/main/java/com/parking/Main.java
```

## 📘 Java Classes
- **Vehicle**: stores registration number & entry time.
- **ParkingSlot**: represents a slot; can hold a `Vehicle`.
- **ParkingService**: core logic (entry, exit, fee, status) and JDBC
   operations.
- **DBConnection**: utility for obtaining a JDBC connection.
- **Main**: console menu loop for user interaction.

## 🛠 Features
1. Vehicle entry with automatic slot allocation.
2. Vehicle exit and parking fee calculation (flat rate ₹10/hour).
3. Display parking lot status.
4. Persistent state using MySQL and JDBC.

## 💾 Database Schema
Run the following SQL in a MySQL client (e.g., `mysql` CLI or workbench):

```sql
CREATE DATABASE IF NOT EXISTS parkingdb;
USE parkingdb;

CREATE TABLE IF NOT EXISTS parking (
    slot_id INT PRIMARY KEY,
    reg_number VARCHAR(20),
    entry_time BIGINT
);
```

> Make sure MySQL is running and accessible at `localhost:3306`. Update
> `DBConnection` credentials if necessary.

## 🚀 Running the Application
1. Compile the source:
   ```sh
   cd "c:/Users/ADMIN/Desktop/Parking Management/ParkingManagement"
   javac -d out src/main/java/com/parking/**/*.java
   ```
2. Run the program:
   ```sh
   java -cp out com.parking.Main
   ```
3. Follow the on-screen menu to enter/exit vehicles and view status.

> You may also set this up as a Maven project by adding a `pom.xml` if you
> prefer, but that's optional for a simple console application.

## ✅ Notes
- The code is kept simple for learning; no advanced frameworks are used.
- Comments are added to help beginners understand each part.
- The `entryTimeMillis` field is stored as `long` (milliseconds since
  epoch) for fee calculation.

Enjoy exploring the parking management system and feel free to extend it!