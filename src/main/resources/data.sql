INSERT INTO category (name) VALUES
 ('Мягкие игрушки'), ('Конструкторы'), ('Куклы'), ('Машинки'), ('Настольные игры');

INSERT INTO product (name, description, price, stock, image_url, category_id) VALUES
 ('Мишка плюшевый', 'Большой мягкий мишка, 40 см', 1200.00, 10, 'https://via.placeholder.com/300x300?text=Bear', 1),
 ('Зайка серый', 'Мягкая игрушка, 25 см', 850.00, 15, 'https://via.placeholder.com/300x300?text=Rabbit', 1),
 ('Конструктор Лего Классик', 'Базовый набор, 500 деталей', 2500.00, 5, 'https://via.placeholder.com/300x300?text=Lego', 2),
 ('Кукла Маша', 'Кукла в платье, 30 см', 990.00, 8, 'https://via.placeholder.com/300x300?text=Doll', 3),
 ('Машинка гоночная', 'Радиоуправляемая, 1:18', 1800.00, 6, 'https://via.placeholder.com/300x300?text=Car', 4),
 ('Монополия', 'Классическая настольная игра', 1500.00, 4, 'https://via.placeholder.com/300x300?text=Monopoly', 5);

INSERT INTO users (login, password, role) VALUES ('admin', 'admin', 'ADMIN');
