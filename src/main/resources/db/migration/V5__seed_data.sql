-- V5__seed_data.sql

INSERT INTO categories (id, name) VALUES
                                      (1, 'Dogs'),
                                      (2, 'Cats'),
                                      (3, 'Fish'),
                                      (4, 'Birds'),
                                      (5, 'Pet Food'),
                                      (6, 'Accessories');

INSERT INTO products (id, category_id, name, description, price, stock_quantity) VALUES
                                                                                     (1, 5, 'Premium Dog Food 5kg', 'High protein dry food for adult dogs', 45.99, 100),
                                                                                     (2, 5, 'Cat Wet Food 12-pack', 'Tuna flavour wet food for cats', 18.99, 150),
                                                                                     (3, 6, 'Dog Collar Medium', 'Adjustable nylon collar', 12.99, 80),
                                                                                     (4, 6, 'Cat Scratching Post', 'Sisal rope scratching post 60cm', 29.99, 40),
                                                                                     (5, 6, 'Fish Tank 20L', 'Starter tank with filter and light', 59.99, 25);

INSERT INTO pets (id, category_id, name, description, price, breed, birth_date, status) VALUES
                                                                                            (1, 1, 'Max',   'Friendly and playful golden retriever puppy', 850.00,  'Golden Retriever', '2024-06-01', 'AVAILABLE'),
                                                                                            (2, 1, 'Bella', 'Well trained German Shepherd',               950.00,  'German Shepherd',  '2024-03-15', 'AVAILABLE'),
                                                                                            (3, 2, 'Luna',  'Affectionate indoor Persian cat',            600.00,  'Persian',          '2024-05-20', 'AVAILABLE'),
                                                                                            (4, 2, 'Milo',  'Playful Siamese kitten',                     550.00,  'Siamese',          '2024-07-01', 'AVAILABLE'),
                                                                                            (5, 4, 'Kiko',  'Talking African Grey parrot',               1200.00, 'African Grey',      '2023-11-10', 'AVAILABLE');