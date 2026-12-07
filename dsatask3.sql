CREATE DATABASE inventory_db;
USE inventory_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);

INSERT INTO products
(product_name, category, price, quantity, supplier)
VALUES
('Samsung Phone', 'Electronics', 25000, 15, 'Samsung'),
('Office Chair', 'Furniture', 4500, 8, 'ABC Traders'),
('Laptop', 'Electronics', 55000, 10, 'Dell'),
('Wooden Table', 'Furniture', 7000, 5, 'XYZ Traders'),
('iPhone', 'Electronics', 65000, 12, 'Apple'),
('Notebook', 'Stationery', 100, 50, 'Classmate'),
('Bluetooth Phone', 'Electronics', 1500, 20, 'Boat'),
('Sofa', 'Furniture', 30000, 4, 'Home Decor'),
('Keyboard', 'Electronics', 800, 25, 'Logitech'),
('Water Bottle', 'Accessories', 500, 0, 'Milton');

SELECT * FROM products;

SELECT product_name, price FROM products;