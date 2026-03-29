-- Active: 1721402610559@@127.0.0.1@3306
---Creat a table named customers
Create Table customers (
    id INTEGER PRIMARY KEY ,
    name TEXT ,
    city TEXT ,
    country TEXT
);

-- Insert data into the customers table
INSERT INTO customers ( id, name, city, country)
VALUES (1, 'john', 'New York', 'USA'),
       (2, 'john doe', 'London', 'UK'),
       (3, 'Jim Smith', 'paris', 'France');
---Select data from the customers table
SELECT *
FROM customers;