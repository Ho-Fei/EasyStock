
-- ==========================================
-- EasyStock Sample Brands
-- ==========================================

INSERT INTO brands (brand_name, description)
VALUES
('Logitech', 'Computer peripherals and accessories'),
('Samsung', 'Electronics and technology products'),
('Razer', 'Gaming peripherals and accessories'),
('Corsair', 'Computer components and gaming equipment'),
('Apple', 'Consumer electronics and accessories')
ON DUPLICATE KEY UPDATE
description = VALUES(description);


-- ==========================================
-- EasyStock Sample Products
-- ==========================================

INSERT INTO products
(product_name, price, brand_id, created_at)

SELECT
    'MX Master 3S',
    99.99,
    brand_id,
    CURRENT_TIMESTAMP
FROM brands
WHERE brand_name = 'Logitech'
AND NOT EXISTS (
    SELECT 1 FROM products
    WHERE product_name = 'MX Master 3S'
);

INSERT INTO products
(product_name, price, brand_id, created_at)

SELECT
    'Galaxy Buds3',
    179.99,
    brand_id,
    CURRENT_TIMESTAMP
FROM brands
WHERE brand_name = 'Samsung'
AND NOT EXISTS (
    SELECT 1 FROM products
    WHERE product_name = 'Galaxy Buds3'
);

INSERT INTO products
(product_name, price, brand_id, created_at)

SELECT
    'DeathAdder V3',
    89.99,
    brand_id,
    CURRENT_TIMESTAMP
FROM brands
WHERE brand_name = 'Razer'
AND NOT EXISTS (
    SELECT 1 FROM products
    WHERE product_name = 'DeathAdder V3'
);

INSERT INTO products
(product_name, price, brand_id, created_at)

SELECT
    'K70 RGB',
    199.99,
    brand_id,
    CURRENT_TIMESTAMP
FROM brands
WHERE brand_name = 'Corsair'
AND NOT EXISTS (
    SELECT 1 FROM products
    WHERE product_name = 'K70 RGB'
);

INSERT INTO products
(product_name, price, brand_id, created_at)

SELECT
    'iPhone 17',
    999.99,
    brand_id,
    CURRENT_TIMESTAMP
FROM brands
WHERE brand_name = 'Apple'
AND NOT EXISTS (
    SELECT 1 FROM products
    WHERE product_name = 'iPhone 17'
);
