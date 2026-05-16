CREATE TABLE carts (
                       id         BIGINT    PRIMARY KEY,
                       user_id    BIGINT    NOT NULL UNIQUE REFERENCES users(id),
                       created_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE cart_items (
                            id         BIGINT PRIMARY KEY,
                            cart_id    BIGINT NOT NULL REFERENCES carts(id),
                            product_id BIGINT NOT NULL REFERENCES products(id),
                            quantity   INT    NOT NULL CHECK (quantity > 0),
                            created_at TIMESTAMP DEFAULT NOW()
);