-- Create order_item table
CREATE TABLE IF NOT EXISTS order_item (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    "product_id" BIGINT,
    "product_name" VARCHAR(255),
    "quantity" INTEGER,
    "category" VARCHAR(255),
    "price" DECIMAL(19,2)
);
