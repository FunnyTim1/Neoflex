INSERT INTO customer (names, surname, address, email, phone) VALUES
('Ivan', 'Ivanov', 'Moscow, Lenina 1', 'ivan@example.com', '+7-900-111-22-33'),
('Petr', 'Petrov', 'SPb, Nevsky 5', 'petr@example.com', '+7-900-222-33-44');

INSERT INTO product (name, price, description, in_stock) VALUES
('Laptop', 1200.00, '15-inch, 16GB RAM', TRUE),
('Mouse', 25.50, 'Wireless', TRUE),
('Keyboard', 45.00, 'Mechanical', FALSE);

INSERT INTO orders (order_date, order_status, payment_method, customer_id)
VALUES (NOW(), 'created', 'CREDIT_CARD', 1);

INSERT INTO order_detail (order_id, product_id, price, quantity) VALUES
(1, 1, 1200.00, 1),
(1, 2, 25.50, 2);
