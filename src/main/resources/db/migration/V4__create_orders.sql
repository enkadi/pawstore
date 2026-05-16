CREATE TABLE orders (
                        id         BIGINT        PRIMARY KEY,
                        user_id    BIGINT        NOT NULL REFERENCES users(id),
                        total      DECIMAL(10,2) NOT NULL CHECK (total > 0),
                        status     VARCHAR(20)   NOT NULL DEFAULT 'PENDING'
                            CHECK (status IN ('PENDING','CONFIRMED','SHIPPED','DELIVERED','CANCELLED')),
                        created_at TIMESTAMP     DEFAULT NOW()
);

CREATE TABLE order_items (
                             id         BIGINT        PRIMARY KEY,
                             order_id   BIGINT        NOT NULL REFERENCES orders(id),
                             product_id BIGINT        NOT NULL REFERENCES products(id),
                             quantity   INT           NOT NULL CHECK (quantity > 0),
                             unit_price DECIMAL(10,2) NOT NULL CHECK (unit_price > 0),
                             created_at TIMESTAMP     DEFAULT NOW()
);