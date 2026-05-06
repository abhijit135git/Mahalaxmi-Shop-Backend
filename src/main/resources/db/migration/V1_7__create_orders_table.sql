-- Create orders table
CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    "orderNumber" VARCHAR(255) UNIQUE NOT NULL,
    "customerName" VARCHAR(255),
    "phoneNumber" VARCHAR(255),
    "total" DECIMAL(19,2),
    "createdAt" TIMESTAMP
);
