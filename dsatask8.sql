USE inventory_db;

-- 1. Increase all product prices by 10%
UPDATE products
SET price = price * 1.10;

-- 2. Update quantity of a particular product
UPDATE products
SET quantity = 30
WHERE product_id = 1;

-- 3. Change category of a product
UPDATE products
SET category = 'Accessories'
WHERE product_id = 2;

-- 4. Delete products whose quantity is zero
DELETE FROM products
WHERE quantity = 0;

-- 5. Display products sorted by price
SELECT * FROM products
ORDER BY price ASC;