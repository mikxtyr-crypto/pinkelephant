INSERT INTO category (name) VALUES
 ('Мягкие игрушки'), ('Конструкторы'), ('Куклы и пупсы'), ('Машинки и техника'), 
 ('Настольные игры'), ('Развивающие игрушки'), ('Спортивные товары');

INSERT INTO product (name, description, price, stock, image_url, category_id) VALUES
-- Мягкие игрушки (1)
('Мишка Тедди', 'Классический плюшевый мишка 40 см', 1500.00, 15, 'https://placehold.co/300x300/ff69b4/white?text=Bear', 1),
('Зайка Пушистик', 'Серый зайка с длинными ушами', 850.00, 20, 'https://placehold.co/300x300/ff69b4/white?text=Rabbit', 1),
('Собачка Дружок', 'Мягкая игрушка, 30 см', 1100.00, 10, 'https://placehold.co/300x300/ff69b4/white?text=Dog', 1),
('Кот Барсик', 'Пушистый кот с бантиком', 1300.00, 12, 'https://placehold.co/300x300/ff69b4/white?text=Cat', 1),
('Единорог Радужный', 'С блестящей гривой, 35 см', 1800.00, 8, 'https://placehold.co/300x300/ff69b4/white?text=Unicorn', 1),
('Слоник Розовый', 'Талисман нашего магазина', 1200.00, 25, 'https://placehold.co/300x300/ff69b4/white?text=Elephant', 1),
('Сова Мудрая', 'Совушка с большими глазами', 900.00, 14, 'https://placehold.co/300x300/ff69b4/white?text=Owl', 1),
('Панда Бамбук', 'Черно-белая панда', 1600.00, 7, 'https://placehold.co/300x300/ff69b4/white?text=Panda', 1),
('Лисичка Рыжая', 'Мягкая лиса, 25 см', 1050.00, 11, 'https://placehold.co/300x300/ff69b4/white?text=Fox', 1),
('Дракончик Спайк', 'Зеленый дракончик', 1400.00, 9, 'https://placehold.co/300x300/ff69b4/white?text=Dragon', 1),
-- Конструкторы (2)
('Конструктор Лего Классик', 'Базовый набор 500 деталей', 2500.00, 10, 'https://placehold.co/300x300/8a2be2/white?text=Lego', 2),
('Лего Полицейский участок', 'Набор с фигурками', 4500.00, 4, 'https://placehold.co/300x300/8a2be2/white?text=Police', 2),
('Конструктор Космический корабль', 'Сборная модель 300 деталей', 3200.00, 6, 'https://placehold.co/300x300/8a2be2/white?text=Space', 2),
('Магнитный конструктор', 'Набор из 50 деталей', 1800.00, 15, 'https://placehold.co/300x300/8a2be2/white?text=Magnet', 2),
('Конструктор Город', 'Домики и машинки', 2100.00, 8, 'https://placehold.co/300x300/8a2be2/white?text=City', 2),
('Блочный конструктор', 'Для самых маленьких, 30 деталей', 950.00, 20, 'https://placehold.co/300x300/8a2be2/white?text=Blocks', 2),
('Лего Техник', 'Гоночный болид', 5500.00, 3, 'https://placehold.co/300x300/8a2be2/white?text=Tech', 2),
('Деревянный конструктор', 'Сказочный замок', 1700.00, 12, 'https://placehold.co/300x300/8a2be2/white?text=Wood', 2),
('Конструктор Робот', 'Трансформируется в машинку', 2800.00, 5, 'https://placehold.co/300x300/8a2be2/white?text=Robot', 2),
('Железная дорога', 'Сборный путь и поезд', 3900.00, 4, 'https://placehold.co/300x300/8a2be2/white?text=Train', 2),
-- Куклы (3)
('Кукла Маша', 'В красивом розовом платье', 990.00, 10, 'https://placehold.co/300x300/ff1493/white?text=Doll', 3),
('Пупс Голышь', 'С аксессуарами, 30 см', 1200.00, 7, 'https://placehold.co/300x300/ff1493/white?text=Baby', 3),
('Барби Спортсменка', 'Кукла в спортивном костюме', 2100.00, 6, 'https://placehold.co/300x300/ff1493/white?text=Barbie', 3),
('Кукла Принцесса', 'С короной и волшебной палочкой', 1500.00, 9, 'https://placehold.co/300x300/ff1493/white?text=Princess', 3),
('Кукла Лол', 'Сюрприз-шар с аксессуарами', 1800.00, 15, 'https://placehold.co/300x300/ff1493/white?text=LOL', 3),
('Пупс Малыш', 'Интерактивный, плачет и смеется', 2500.00, 5, 'https://placehold.co/300x300/ff1493/white?text=Kid', 3),
('Кукла Ведьмочка', 'Костюм на Хэллоуин', 1300.00, 4, 'https://placehold.co/300x300/ff1493/white?text=Witch', 3),
('Набор одежды для кукол', '3 платья в комплекте', 600.00, 20, 'https://placehold.co/300x300/ff1493/white?text=Clothes', 3),
-- Машинки (4)
('Машинка гоночная', 'Радиоуправляемая, 1:18', 1800.00, 10, 'https://placehold.co/300x300/4a00e0/white?text=Car', 4),
('Самосвал огромный', 'Пластиковая модель 40 см', 1500.00, 5, 'https://placehold.co/300x300/4a00e0/white?text=Truck', 4),
('Пожарная машина', 'Со звуком и мигалками', 1200.00, 8, 'https://placehold.co/300x300/4a00e0/white?text=Fire', 4),
('Вертолет на радиоуправлении', 'Летает и светится', 3200.00, 4, 'https://placehold.co/300x300/4a00e0/white?text=Helicopter', 4),
('Трактор с прицепом', 'Для сюжетных игр', 900.00, 12, 'https://placehold.co/300x300/4a00e0/white?text=Tractor', 4),
('Поезд металлический', 'С вагонами, 50 см', 1100.00, 7, 'https://placehold.co/300x300/4a00e0/white?text=Train', 4),
('Мотоцикл спорт', 'С водителем', 850.00, 9, 'https://placehold.co/300x300/4a00e0/white?text=Moto', 4),
('Спецтехника Эвакуатор', 'Поднимает другие машинки', 1600.00, 6, 'https://placehold.co/300x300/4a00e0/white?text=Truck', 4),
('Джип внедорожник', 'Большие колеса', 1400.00, 11, 'https://placehold.co/300x300/4a00e0/white?text=Jeep', 4),
-- Настольные игры (5)
('Монополия', 'Классическая настольная игра', 1500.00, 10, 'https://placehold.co/300x300/ff5ca1/white?text=Game', 5),
('Дженга', 'Башня из деревянных брусков', 900.00, 15, 'https://placehold.co/300x300/ff5ca1/white?text=Jenga', 5),
('Мафия', 'Карточная игра для компании', 600.00, 20, 'https://placehold.co/300x300/ff5ca1/white?text=Mafia', 5),
('Шахматы', 'Деревянная доска и фигуры', 1200.00, 8, 'https://placehold.co/300x300/ff5ca1/white?text=Chess', 5),
('Твистер', 'Игра для активной компании', 1100.00, 7, 'https://placehold.co/300x300/ff5ca1/white?text=Twister', 5),
('Пазл 1000 деталей', 'Картина с природой', 800.00, 12, 'https://placehold.co/300x300/ff5ca1/white?text=Puzzle', 5),
('Имаджинариум', 'Ассоциативная игра', 1900.00, 5, 'https://placehold.co/300x300/ff5ca1/white?text=Game', 5),
('Настольный футбол', 'Мини-версия для дома', 2500.00, 3, 'https://placehold.co/300x300/ff5ca1/white?text=Football', 5),
-- Развивающие (6)
('Азбука магнитная', 'Учим буквы', 450.00, 25, 'https://placehold.co/300x300/ff2a85/white?text=ABC', 6),
('Сортер с фигурами', 'Деревянная пирамидка', 700.00, 18, 'https://placehold.co/300x300/ff2a85/white?text=Sorter', 6),
('Счеты детские', 'Учимся считать', 350.00, 30, 'https://placehold.co/300x300/ff2a85/white?text=Math', 6),
('Пластилин 12 цветов', 'Мягкий, не пачкает руки', 300.00, 40, 'https://placehold.co/300x300/ff2a85/white?text=Clay', 6),
('Набор для рисования', 'Фломастеры, карандаши, краски', 850.00, 15, 'https://placehold.co/300x300/ff2a85/white?text=Art', 6),
('Микроскоп детский', 'Увеличивает в 100 раз', 2200.00, 6, 'https://placehold.co/300x300/ff2a85/white?text=Micro', 6),
('Говорящая азбука', 'Плакат со звуками', 950.00, 10, 'https://placehold.co/300x300/ff2a85/white?text=ABC', 6),
-- Спортивные (7)
('Мяч футбольный', 'Размер 4, для детей', 800.00, 15, 'https://placehold.co/300x300/240b36/white?text=Ball', 7),
('Скакалка', 'Разноцветная, 2 метра', 250.00, 25, 'https://placehold.co/300x300/240b36/white?text=Rope', 7),
('Баскетбольное кольцо', 'Навесное на дверь', 1100.00, 8, 'https://placehold.co/300x300/240b36/white?text=Ring', 7),
('Санки пластиковые', 'Для зимних прогулок', 1400.00, 5, 'https://placehold.co/300x300/240b36/white?text=Sled', 7),
('Беговел', 'Детский велосипед без педалей', 3200.00, 3, 'https://placehold.co/300x300/240b36/white?text=Bike', 7);

INSERT INTO users (login, password, role) VALUES ('admin', 'admin', 'ADMIN');