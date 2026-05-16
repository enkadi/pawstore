CREATE TABLE categories (
                            id   BIGINT       PRIMARY KEY,
                            name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE products (
                          id             BIGINT         PRIMARY KEY,
                          category_id    BIGINT         NOT NULL REFERENCES categories(id),
                          name           VARCHAR(255)   NOT NULL,
                          description    TEXT,
                          price          DECIMAL(10,2)  NOT NULL CHECK (price > 0),
                          stock_quantity INT            NOT NULL DEFAULT 0 CHECK (stock_quantity >= 0),
                          created_at     TIMESTAMP      DEFAULT NOW()
);

CREATE TABLE pets (
                      id          BIGINT        PRIMARY KEY,
                      category_id BIGINT        NOT NULL REFERENCES categories(id),
                      name        VARCHAR(255)  NOT NULL,
                      description TEXT,
                      price       DECIMAL(10,2) NOT NULL CHECK (price > 0),
                      breed       VARCHAR(100),
                      birth_date  DATE,
                      status      VARCHAR(20)   NOT NULL DEFAULT 'AVAILABLE'
                          CHECK (status IN ('AVAILABLE','SOLD','RESERVED')),
                      created_at  TIMESTAMP     DEFAULT NOW()
);