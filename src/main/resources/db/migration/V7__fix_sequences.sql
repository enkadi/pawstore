CREATE SEQUENCE IF NOT EXISTS users_id_seq START 1;
ALTER TABLE users ALTER COLUMN id SET DEFAULT nextval('users_id_seq');

CREATE SEQUENCE IF NOT EXISTS products_id_seq START 100;
ALTER TABLE products ALTER COLUMN id SET DEFAULT nextval('products_id_seq');

CREATE SEQUENCE IF NOT EXISTS pets_id_seq START 100;
ALTER TABLE pets ALTER COLUMN id SET DEFAULT nextval('pets_id_seq');

CREATE SEQUENCE IF NOT EXISTS categories_id_seq START 100;
ALTER TABLE categories ALTER COLUMN id SET DEFAULT nextval('categories_id_seq');

CREATE SEQUENCE IF NOT EXISTS orders_id_seq START 1;
ALTER TABLE orders ALTER COLUMN id SET DEFAULT nextval('orders_id_seq');

CREATE SEQUENCE IF NOT EXISTS carts_id_seq START 1;
ALTER TABLE carts ALTER COLUMN id SET DEFAULT nextval('carts_id_seq');

CREATE SEQUENCE IF NOT EXISTS cart_items_id_seq START 1;
ALTER TABLE cart_items ALTER COLUMN id SET DEFAULT nextval('cart_items_id_seq');

CREATE SEQUENCE IF NOT EXISTS order_items_id_seq START 1;
ALTER TABLE order_items ALTER COLUMN id SET DEFAULT nextval('order_items_id_seq');