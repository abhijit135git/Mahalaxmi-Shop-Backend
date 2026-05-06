-- Add orders from last month
INSERT INTO orders ("orderNumber", "customerName", "phoneNumber", "total", "createdAt") VALUES 
('ORD-20250401', 'John Doe', '555-0101', 59.98, '2025-04-01 10:30:00'),
('ORD-20250405', 'Jane Smith', '555-0102', 79.99, '2025-04-05 14:15:00'),
('ORD-20250410', 'Bob Johnson', '555-0103', 119.97, '2025-04-10 09:45:00'),
('ORD-20250415', 'Alice Brown', '555-0104', 39.99, '2025-04-15 16:20:00'),
('ORD-20250420', 'Charlie Wilson', '555-0105', 99.98, '2025-04-20 11:00:00'),
('ORD-20250425', 'Diana Lee', '555-0106', 149.97, '2025-04-25 13:30:00'),
('ORD-20250428', 'Edward Davis', '555-0107', 69.97, '2025-04-28 15:45:00'),
('ORD-20250430', 'Fiona Miller', '555-0108', 89.99, '2025-04-30 10:00:00');

-- Add order items for each order
INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(1, 'T-Shirt', 2, 'Clothing', 19.99),
(3, 'Sneakers', 1, 'Footwear', 79.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(2, 'Jeans', 1, 'Clothing', 49.99),
(5, 'Watch', 1, 'Accessories', 59.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(6, 'Hoodie', 2, 'Clothing', 34.99),
(3, 'Sneakers', 1, 'Footwear', 79.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(4, 'Backpack', 1, 'Accessories', 39.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(1, 'T-Shirt', 3, 'Clothing', 19.99),
(2, 'Jeans', 1, 'Clothing', 49.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(3, 'Sneakers', 1, 'Footwear', 79.99),
(5, 'Watch', 1, 'Accessories', 59.99),
(7, 'Sunglasses', 1, 'Accessories', 29.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(6, 'Hoodie', 1, 'Clothing', 34.99),
(1, 'T-Shirt', 1, 'Clothing', 19.99),
(8, 'Cap', 1, 'Accessories', 14.99);

INSERT INTO order_item ("product_id", "product_name", "quantity", "category", "price") VALUES 
(2, 'Jeans', 1, 'Clothing', 49.99),
(4, 'Backpack', 1, 'Accessories', 39.99);
