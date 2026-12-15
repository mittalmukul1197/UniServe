create database  if not exists uniserve;
use uniserve;
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    role VARCHAR(20),
    student_id VARCHAR(30) unique,
    course VARCHAR(50),
    year INT,
    employee_id VARCHAR(30),
    designation VARCHAR(50)
);


CREATE TABLE menu_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    category VARCHAR(50) NOT NULL,
    available BOOLEAN DEFAULT TRUE
);


CREATE TABLE orders (
    order_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    total_amount DOUBLE,
    status VARCHAR(30),
    token_number VARCHAR(50),
    FOREIGN KEY (student_id) REFERENCES users(id)
);

CREATE TABLE order_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    menu_item_id INT,
    quantity INT,
    price DOUBLE,
    FOREIGN KEY (order_id) REFERENCES orders(order_id),
    FOREIGN KEY (menu_item_id) REFERENCES menu_items(id)
);

CREATE TABLE payments (
    payment_id INT PRIMARY KEY AUTO_INCREMENT,
    order_id INT,
    amount DOUBLE,
    payment_method VARCHAR(30),
    payment_status VARCHAR(30),
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);

CREATE TABLE order_status_history (
    history_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    update_time DATETIME NOT NULL,
    FOREIGN KEY (order_id) REFERENCES orders(order_id)
);
INSERT INTO menu_items(name, price, category, available)
VALUES
('Veg Burger', 80, 'FAST_FOOD', TRUE),
('Cold Coffee', 60, 'BEVERAGES', TRUE),
('Pizz', 150, 'FAST_FOOD',TRUE),
('Samosa', 20, 'SNACKS', TRUE);

INSERT INTO users
(name, email, password, role, student_id, course, year)
VALUES
('student', 'student@gmail.com', 'student','STUDENT', 'ST101', 'CSE AIML', 2025),
('Rahul Sharma', 'rahul@gmail.com', 'rahul123','STUDENT', 'ST102', 'CSE AIML', 2025),
('Aman Verma', 'aman@gmail.com', 'aman123','STUDENT', 'ST103', 'CSE AIML', 2025);

Insert into users
(name, email, password,employee_id,designation)
values
('Staff','staff@gmail.com',1234,'EMP101','Manager');


show tables;
