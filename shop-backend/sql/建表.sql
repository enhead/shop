CREATE SCHEMA if not exists mall;
USE mall;

-- 创建 admin 表
CREATE TABLE admins (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                        account VARCHAR(255) UNIQUE NOT NULL,
                        name VARCHAR(64) NOT NULL,
                        pwd VARCHAR(255) NOT NULL
);

-- 创建 comment 表
CREATE TABLE comments (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                          userId BIGINT NOT NULL,
                          goodsId BIGINT NOT NULL,
                          goodsDetailId BIGINT NOT NULL,
                          orderId BIGINT NOT NULL,
                          content VARCHAR(500),
                          score INT NOT NULL,
                          createtime DATETIME NOT NULL
);

-- 创建 goodsDetail 表
CREATE TABLE goodsDetails (
                              id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                              goodsId BIGINT NOT NULL,
                              specName VARCHAR(500) NOT NULL,
                              stockNum INT NOT NULL DEFAULT 0,
                              unitPrice FLOAT NOT NULL,
                              updatetime DATETIME NOT NULL,
                              createtime DATETIME NOT NULL
);

-- 创建 goods 表
CREATE TABLE goods (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                       name VARCHAR(500) NOT NULL,
                       typeId BIGINT NOT NULL,
                       img VARCHAR(500),
                       `desc` TEXT,
                       updatetime DATETIME NOT NULL,
                       createtime DATETIME NOT NULL
);

-- 创建 message 表
CREATE TABLE messages (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                          userId BIGINT NOT NULL,
                          goodsId BIGINT NOT NULL,
                          content VARCHAR(500) NOT NULL,
                          state INT NOT NULL DEFAULT 0,  -- 将 ENUM 改为 INT
                          createtime DATETIME NOT NULL
);

-- 创建 order 表
CREATE TABLE orders (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                        userId BIGINT NOT NULL,
                        goodsDetailId BIGINT NOT NULL,
                        goodsNum INT NOT NULL,
                        amount FLOAT NOT NULL,
                        state INT NOT NULL DEFAULT 0,  -- 将 ENUM 改为 INT
                        updatetime DATETIME NOT NULL,
                        createtime DATETIME NOT NULL
);

-- 创建 replies 表
CREATE TABLE replies (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                         messageId BIGINT NOT NULL,
                         content VARCHAR(500) NOT NULL,
                         createtime DATETIME NOT NULL
);

-- 创建 type 表
CREATE TABLE types (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                       name VARCHAR(255) NOT NULL
);

-- 创建 user 表
CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL,
                       email VARCHAR(64) UNIQUE NOT NULL,
                       pwd VARCHAR(255) NOT NULL,
                       nickname VARCHAR(64) UNIQUE NOT NULL,
                       sex INT NOT NULL DEFAULT 0,  -- 将 ENUM 改为 INT
                       recipient VARCHAR(64),
                       address VARCHAR(500),
                       phone VARCHAR(64),
                       headimg VARCHAR(500) NOT NULL DEFAULT 'http://tvax4.sinaimg.cn/crop.0.0.480.480.180/768c39d5ly8fjje1d0teej20dc0dcq35.jpg',
                       updatetime DATETIME NOT NULL,
                       createtime DATETIME NOT NULL
);

-- 插入 admin 数据
INSERT INTO admins (account, name, pwd) VALUES
                                            ('admin1', 'Admin One', 'password1'),
                                            ('admin2', 'Admin Two', 'password2');

-- 插入 user 数据
INSERT INTO users (email, pwd, nickname, sex, recipient, address, phone, headimg, updatetime, createtime) VALUES
                                                                                                              ('user1@example.com', 'password1', 'User One', 1, 'John Doe', '123 Main St', '1234567890', 'http://example.com/user1.jpg', NOW(), NOW()),
                                                                                                              ('user2@example.com', 'password2', 'User Two', 2, 'Jane Smith', '456 Elm St', '0987654321', 'http://example.com/user2.jpg', NOW(), NOW()),
                                                                                                              ('user3@example.com', 'password3', 'User Three', 0, 'Alice Johnson', '789 Oak St', '5555555555', 'http://example.com/user3.jpg', NOW(), NOW());

-- 插入 type 数据
INSERT INTO types (name) VALUES
                             ('Electronics'),
                             ('Clothing'),
                             ('Books');

-- 插入 goods 数据
INSERT INTO goods (name, typeId, img, `desc`, updatetime, createtime) VALUES
                                                                          ('Smartphone', 1, 'http://example.com/smartphone.jpg', 'Latest smartphone with amazing features.', NOW(), NOW()),
                                                                          ('T-Shirt', 2, 'http://example.com/tshirt.jpg', 'Comfortable cotton t-shirt.', NOW(), NOW()),
                                                                          ('Fiction Book', 3, 'http://example.com/book.jpg', 'Interesting fiction novel.', NOW(), NOW());

-- 插入 goodsDetail 数据
INSERT INTO goodsDetails (goodsId, specName, stockNum, unitPrice, updatetime, createtime) VALUES
                                                                                              (1, '64GB', 100, 699.99, NOW(), NOW()),
                                                                                              (1, '128GB', 50, 799.99, NOW(), NOW()),
                                                                                              (2, 'Size M', 200, 19.99, NOW(), NOW()),
                                                                                              (2, 'Size L', 150, 19.99, NOW(), NOW()),
                                                                                              (3, 'Paperback', 300, 9.99, NOW(), NOW());

-- 插入 order 数据
INSERT INTO orders (userId, goodsDetailId, goodsNum, amount, state, updatetime, createtime) VALUES
                                                                                                (1, 1, 2, 1399.98, 1, NOW(), NOW()),
                                                                                                (2, 3, 1, 9.99, 0, NOW(), NOW()),
                                                                                                (3, 4, 3, 59.97, 0, NOW(), NOW());

-- 插入 comment 数据
INSERT INTO comments (userId, goodsId, goodsDetailId, orderId, content, score, createtime) VALUES
                                                                                               (1, 1, 1, 1, 'Great smartphone! Highly recommend.', 5, NOW()),
                                                                                               (2, 2, 3, 2, 'The t-shirt is very comfortable.', 4, NOW()),
                                                                                               (3, 3, 5, 3, 'Interesting story, couldn\'t put it down.', 5, NOW());

-- 插入 message 数据
INSERT INTO messages (userId, goodsId, content, state, createtime) VALUES
                                                                       (1, 1, 'When will the next shipment arrive?', 0, NOW()),
                                                                       (2, 2, 'Can I return this item if it doesn\'t fit?', 0, NOW());

-- 插入 replies 数据
INSERT INTO replies (messageId, content, createtime) VALUES
                                                         (1, 'The next shipment is expected next week.', NOW()),
                                                         (2, 'Yes, you can return items within 30 days.', NOW());
