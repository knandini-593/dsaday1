USE inventory_db;

-- 1. Products costing more than 1000
SELECT * FROM products
WHERE price > 1000;

-- 2. Products with quantity below 10
SELECT * FROM products
WHERE quantity < 10;

-- 3. Electronics or Furniture products
SELECT * FROM products
WHERE category IN ('Electronics', 'Furniture');

-- 4. Products whose names contain Phone
SELECT * FROM products
WHERE product_name LIKE '%Phone%';

-- 5. Products with prices between 500 and 5000
SELECT * FROM products
WHERE price BETWEEN 500 AND 5000;