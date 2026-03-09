CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       first_name VARCHAR(100),
                       last_name VARCHAR(100),
                       is_active BOOLEAN DEFAULT TRUE
);

CREATE TABLE restaurants (
                             id BIGSERIAL PRIMARY KEY,
                             name VARCHAR(255) NOT NULL,
                             address VARCHAR(255) NOT NULL
);

CREATE TABLE dishes (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        description TEXT,
                        price DECIMAL(19, 2) NOT NULL,
                        is_available BOOLEAN DEFAULT TRUE,
                        restaurant_id BIGINT REFERENCES restaurants(id)
);

CREATE TABLE orders (
                        id BIGSERIAL PRIMARY KEY,
                        user_id BIGINT NOT NULL REFERENCES users(id),
                        status VARCHAR(50) NOT NULL, -- PENDING, CONFIRMED, DELIVERED, CANCELLED
                        created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE order_dishes (
                              order_id BIGINT NOT NULL REFERENCES orders(id),
                              dish_id BIGINT NOT NULL REFERENCES dishes(id),
                              PRIMARY KEY (order_id, dish_id)
);