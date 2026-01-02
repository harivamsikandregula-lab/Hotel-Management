# Hotel-Management
🏨 Hotel Reservation System (Java JDBC)
A lightweight, console-based Java application to manage hotel bookings. This project uses JDBC to connect to a MySQL database, allowing for full CRUD (Create, Read, Update, Delete) operations on guest reservations.

✨ Features
Reserve a Room: Add new guest details and allot room numbers.

View Reservations: Display a complete list of all current bookings.

Get Room Number: Quickly find a guest's room number using their ID and name.

Update Reservation: Modify existing booking details (name, room, or contact).

Delete Reservation: Remove a reservation from the system.

🛠️ Prerequisites
Java JDK (8 or higher)

MySQL Server

MySQL Connector/J (JDBC Driver)

🗄️ Database Setup
Before running the application, create a database named hotel and a table named reservation. You can use the following SQL script:

SQL

CREATE DATABASE hotel;

USE hotel;

CREATE TABLE reservation (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    room_number INT NOT NULL,
    contact_number VARCHAR(15) NOT NULL,
    reservatio_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
Note: The Java code specifically looks for a column named reservatio_date.

🚀 Getting Started
**Using IntelliJ is recommended choice**

Configure Credentials: Open Main.java and update the database credentials to match your local MySQL setup:

Java

#set the Environment before the Conneciton

private static String url = "jdbc:mysql://localhost:3306/hotel";
private static String user = "your_username";
private static String pass = "your_password";
Add the Driver: Ensure the mysql-connector-java.jar is added to your project's classpath.

Compile and Run:
  Bash:
    javac Main.java
    java Main


📂 Project Structure
Main.java: Contains the core logic, JDBC connection handling, and the console-based menu system.
