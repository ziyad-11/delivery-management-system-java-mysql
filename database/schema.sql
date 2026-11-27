
CREATE DATABASE IF NOT EXISTS delivery_db;
USE delivery_db;

CREATE TABLE IF NOT EXISTS deliveries (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    order_time INT NOT NULL,
    travel_time INT NOT NULL,
    driver_id INT NULL,
    completion_time INT NULL,
    status VARCHAR(20) NOT NULL
);
