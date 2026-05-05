-- Flyway migration for creating the Product table

CREATE TABLE IF NOT EXISTS product (
                                       name TEXT PRIMARY KEY,
                                       category TEXT,
                                       description TEXT,
                                       stock INTEGER,
                                       price NUMERIC,
                                       size TEXT
);