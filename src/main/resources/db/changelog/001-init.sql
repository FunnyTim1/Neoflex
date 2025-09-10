CREATE TABLE customer (
    id BIGSERIAL PRIMARY KEY,
    names VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    address VARCHAR(255),
    email VARCHAR(150) UNIQUE NOT NULL,
    phone VARCHAR(50)
);

CREATE TYPE order_status_enum AS ENUM ('created','processing','cancelled','shipped');
CREATE TYPE payment_method_enum AS ENUM ('CREDIT_CARD','PAY_PAL','ON_RECEIPT');

CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    order_date TIMESTAMP NOT NULL DEFAULT NOW(),
    order_status order_status_enum NOT NULL DEFAULT 'created',
    payment_method payment_method_enum NOT NULL,
    customer_id BIGINT NOT NULL REFERENCES customer(id)
);

CREATE TABLE product (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    price NUMERIC(12,2) NOT NULL,
    description TEXT,
    in_stock BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE order_detail (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES product(id),
    price NUMERIC(12,2) NOT NULL,
    quantity INT NOT NULL
);
