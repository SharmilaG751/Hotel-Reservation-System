# Hotel Reservation System

## Project Overview
The Hotel Reservation System is a Java-based application developed using JDBC and MySQL. It helps manage hotel rooms, customers, reservations, and payments.

## Technologies Used
- Java
- MySQL
- JDBC
- VS Code
- MySQL Connector/J

## Features
1. View All Rooms
2. Register Customer
3. Book Room
4. View Reservations
5. Cancel Reservation
6. Make Payment
7. View Payment Details

## Database Tables
- Rooms
- Customers
- Reservations
- Payments

## How to Run

1. Install Java JDK and MySQL.
2. Create the `HotelReservationDB` database and required tables.
3. Add MySQL Connector/J to the `lib` folder.
4. Configure the `DB_PASSWORD` environment variable with your MySQL password.
5. Open the project folder in the terminal.
6. Compile:

```cmd
javac -cp ".;lib/mysql-connector-j-26.10.0.jar.jar" *.java
```

7. Run:

```cmd
java -cp ".;lib/mysql-connector-j-26.10.0.jar.jar" Main
```

## Developer
Sharmila G
