-- Create database and tables for Online Food Ordering
CREATE DATABASE IF NOT EXISTS online_food_db;
USE online_food_db;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(20) DEFAULT 'customer'
);

CREATE TABLE IF NOT EXISTS food (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(200),
  category VARCHAR(100),
  price DOUBLE
);

CREATE TABLE IF NOT EXISTS orders (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  total_amount DOUBLE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS order_items (
  id INT AUTO_INCREMENT PRIMARY KEY,
  order_id INT,
  food_id INT,
  food_name VARCHAR(200),
  qty INT,
  price DOUBLE,
  FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE
);

-- sample data
INSERT INTO users (username,password,role) VALUES ('user1','pass1','customer') ON DUPLICATE KEY UPDATE username=username;
INSERT INTO food (name,category,price) VALUES 
('Margherita Pizza','Pizza',299.0),
('Veg Burger','Burgers',129.0),
('Pasta Alfredo','Pasta',199.0)
ON DUPLICATE KEY UPDATE name = name;
