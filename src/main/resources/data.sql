INSERT INTO category (name) VALUES
 ('Мягкие игрушки'), ('Конструкторы'), ('Куклы и пупсы'), ('Машинки'), ('Настольные игры');

INSERT INTO product (name, description, price, stock, image_url, category_id) VALUES
('Мишка Тедди', 'Классический плюшевый мишка 40 см', 1500.00, 15, 'https://placehold.co/300x300/ff69b4/white?text=Bear', 1),
('Зайка Пушистик', 'Серый зайка с длинными ушами', 850.00, 20, 'https://placehold.co/300x300/ff69b4/white?text=Rabbit', 1),
('Конструктор Лего Классик', 'Базовый набор 500 деталей', 2500.00, 10, 'https://placehold.co/300x300/8a2be2/white?text=Lego', 2),
('Лего Полицейский участок', 'Набор с фигурками', 4500.00, 4, 'https://placehold.co/300x300/8a2be2/white?text=Police', 2),
('Кукла Маша', 'В красивом розовом платье', 990.00, 10, 'https://placehold.co/300x300/ff1493/white?text=Doll', 3),
('Пупс Голышь', 'С аксессуарами, 30 см', 1200.00, 7, 'https://placehold.co/300x300/ff1493/white?text=Baby', 3),
('Машинка гоночная', 'Радиоуправляемая, 1:18', 1800.00, 10, 'https://placehold.co/300x300/4a00e0/white?text=Car', 4),
('Самосвал огромный', 'Пластиковая модель 40 см', 1500.00, 5, 'https://placehold.co/300x300/4a00e0/white?text=Truck', 4),
('Монополия', 'Классическая настольная игра', 1500.00, 10, 'https://placehold.co/300x300/ff5ca1/white?text=Game', 5),
('Дженга', 'Башня из деревянных брусков', 900.00, 15, 'https://placehold.co/300x300/ff5ca1/white?text=Jenga', 5);

INSERT INTO users (login, password, role) VALUES ('admin', 'admin', 'ADMIN');