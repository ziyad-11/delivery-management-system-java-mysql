# Delivery Management System

A Java-based delivery management system that simulates customer order allocation to available delivery drivers. The application manages driver availability, calculates delivery completion times, analyzes delivery capacity, and stores delivery records in a MySQL database.

## Overview

The system assigns incoming customer orders to available drivers based on their availability and delivery completion times. It also identifies rejected orders when no driver is available and generates basic delivery performance and capacity insights.

The application uses Java for the delivery allocation logic and MySQL for storing delivery records through JDBC.

## Features

- **Automatic Order Assignment:** Assigns customer orders to available delivery drivers.
- **Driver Availability Management:** Checks whether a driver is available before assigning a new order.
- **Delivery Time Calculation:** Calculates expected completion time using order time and travel time.
- **Order Rejection Handling:** Identifies and tracks orders that cannot be assigned.
- **Driver Workload Tracking:** Displays the number of deliveries handled by each driver.
- **Delivery Performance Analysis:** Calculates total orders, assigned orders, rejected orders, success rate, and rejection rate.
- **Capacity Insights:** Provides a basic recommendation when delivery demand exceeds available driver capacity.
- **Input Validation:** Checks customer count, driver count, travel time, and chronological order times.
- **MySQL Integration:** Stores delivery assignments and their statuses in a MySQL database.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Application logic and order allocation |
| MySQL 8.0 | Database management |
| JDBC | Java-MySQL connectivity |
| MySQL Connector/J | Database driver |
| MySQL Workbench | Database setup and management |
| Visual Studio Code | Development environment |

## Project Structure

```text
delivery-management-system/
│
├── src/
│   └── Main.java
│
├── database/
│   └── schema.sql
│
├── lib/
│   └── mysql-connector-j-26.7.0.jar
│
├── docs/
│   └── TestCases.md
│
└── README.md
```

## How It Works

1. The user enters the total number of customers and available drivers.
2. The user provides the order time and travel time for each customer.
3. The application validates the entered information.
4. It checks driver availability for each incoming order.
5. If a driver is available, the order is assigned and its completion time is calculated.
6. If no driver is available, the order is marked as rejected.
7. The application displays driver workloads and delivery performance statistics.
8. Finally, the delivery records are stored in MySQL using JDBC.

## Database Setup

1. Install and start MySQL Server.
2. Open MySQL Workbench and connect to your local MySQL server.
3. Open the `database/schema.sql` file.
4. Execute the SQL script.

The script creates the database:

```sql
delivery_db
```

It also creates a `deliveries` table containing customer and delivery information.

## How to Run

### Prerequisites

- Java Development Kit (JDK) 17 or later.
- MySQL Server 8.0.
- MySQL Connector/J library.

### Step 1: Clone the Repository

```bash
git clone https://github.com/ziyad-11/delivery-management-system-java-mysql.git
```

### Step 2: Navigate to the Project

```bash
cd delivery-management-system-java-mysql
```

### Step 3: Compile the Java Program

For Windows PowerShell:

```powershell
javac -cp "lib\mysql-connector-j-26.7.0.jar" src\Main.java
```

### Step 4: Run the Application

```powershell
java -cp "src;lib\mysql-connector-j-26.7.0.jar" Main
```

### Step 5: Enter the Required Information

- Number of customers.
- Number of available drivers.
- Order time and travel time for each customer.
- MySQL root password when prompted.

Make sure MySQL Server is running and the `delivery_db` database has been created before running the application.

## Database Records

The `deliveries` table stores the following information:

| Column | Description |
|---|---|
| customer_id | Unique customer identifier |
| order_time | Time when the order was placed |
| travel_time | Estimated delivery duration |
| driver_id | Assigned driver identifier |
| completion_time | Expected delivery completion time |
| status | Assignment status (`ASSIGNED` or `REJECTED`) |

**Note:** The application clears existing delivery records before saving a new simulation. Therefore, the database stores records from the latest simulation run only.

## Assumptions and Limitations

- Orders must be entered in chronological order.
- Order times must be non-negative.
- Travel times must be positive.
- A driver becomes available when their previous delivery completion time is equal to or earlier than the next order time.
- Delivery completion time is calculated as order time plus travel time.
- The application uses simulated order and travel times.
- Real-time GPS tracking, traffic updates, and unexpected delivery delays are not included.

## Test Cases

Test scenarios and expected results are documented in:

`docs/TestCases.md`

These cover normal delivery allocation, driver availability, multiple drivers, invalid inputs, and database integration.

## Future Improvements

- Store multiple simulation runs instead of replacing previous records.
- Implement real-time traffic and route information.
- Introduce driver performance analytics.
- Generate delivery trend reports and visual dashboards.
- Improve delivery allocation using more advanced scheduling algorithms.

---

**Project:** Delivery Management System  
**Language:** Java  
**Database:** MySQL  
**Connectivity:** JDBC
