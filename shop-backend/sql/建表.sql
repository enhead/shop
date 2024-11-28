-- TODO 待做：改下各种表的默认信息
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
                                            ('admin2', 'Admin Two', 'password2'),
                                            ('2790440179','wawu','123456');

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
/*-- 创建数据库和选择数据库
CREATE SCHEMA if not exists mall; -- 如果数据库 mall 不存在，则创建
USE mall; -- 选择 mall 数据库

-- 创建 admin 表，用于存储管理员信息
CREATE TABLE admins (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 管理员ID，自增主键
                        account VARCHAR(255) UNIQUE NOT NULL, -- 管理员账号，唯一且不能为空
                        name VARCHAR(64) NOT NULL, -- 管理员姓名
                        pwd VARCHAR(255) NOT NULL -- 管理员密码
);

-- 创建 comment 表，用于存储商品评价信息
CREATE TABLE comments (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 评价ID，自增主键
                          userId BIGINT NOT NULL, -- 评价用户的ID
                          goodsId BIGINT NOT NULL, -- 商品ID
                          goodsDetailId BIGINT NOT NULL, -- 商品规格详情ID
                          orderId BIGINT NOT NULL, -- 订单ID
                          content VARCHAR(500), -- 评价内容
                          score INT NOT NULL, -- 评分（如 1-5 分）
                          createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 goodsDetails 表，用于存储商品的规格信息
CREATE TABLE goodsDetails (
                              id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 商品详情ID，自增主键
                              goodsId BIGINT NOT NULL, -- 所属商品的ID
                              specName VARCHAR(500) NOT NULL, -- 规格名称（如颜色、存储大小）
                              stockNum INT NOT NULL DEFAULT 0, -- 库存数量
                              unitPrice FLOAT NOT NULL, -- 单价
                              updatetime DATETIME NOT NULL, -- 更新时间
                              createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 goods 表，用于存储商品的基础信息
CREATE TABLE goods (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 商品ID，自增主键
                       name VARCHAR(500) NOT NULL, -- 商品名称
                       typeId BIGINT NOT NULL, -- 商品类别ID
                       img VARCHAR(500), -- 商品图片URL
                       `desc` TEXT, -- 商品描述
                       updatetime DATETIME NOT NULL, -- 更新时间
                       createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 message 表，用于存储用户的留言信息
CREATE TABLE messages (
                          id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 留言ID，自增主键
                          userId BIGINT NOT NULL, -- 留言用户的ID
                          goodsId BIGINT NOT NULL, -- 商品ID
                          content VARCHAR(500) NOT NULL, -- 留言内容
                          state INT NOT NULL DEFAULT 0, -- 留言状态（0-未回复，1-已回复）
                          createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 order 表，用于存储订单信息
CREATE TABLE orders (
                        id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 订单ID，自增主键
                        userId BIGINT NOT NULL, -- 下单用户的ID
                        goodsDetailId BIGINT NOT NULL, -- 订单中的商品规格详情ID
                        goodsNum INT NOT NULL, -- 商品数量
                        amount FLOAT NOT NULL, -- 订单金额
                        state INT NOT NULL DEFAULT 0, -- 订单状态
                        updatetime DATETIME NOT NULL, -- 更新时间
                        createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 replies 表，用于存储留言的回复信息
CREATE TABLE replies (
                         id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 回复ID，自增主键
                         messageId BIGINT NOT NULL, -- 所回复留言的ID
                         content VARCHAR(500) NOT NULL, -- 回复内容
                         createtime DATETIME NOT NULL -- 创建时间
);

-- 创建 type 表，用于存储商品类别信息
CREATE TABLE types (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 类别ID，自增主键
                       name VARCHAR(255) NOT NULL -- 类别名称
);

-- 创建 user 表，用于存储用户信息
CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT NOT NULL, -- 用户ID，自增主键
                       email VARCHAR(64) UNIQUE NOT NULL, -- 用户邮箱，唯一且不能为空
                       pwd VARCHAR(255) NOT NULL, -- 用户密码
                       nickname VARCHAR(64) UNIQUE NOT NULL, -- 用户昵称，唯一且不能为空
                       sex INT NOT NULL DEFAULT 0, -- 性别（0-保密，1-男性，2-女性）
                       recipient VARCHAR(64), -- 收件人姓名
                       address VARCHAR(500), -- 收货地址
                       phone VARCHAR(64), -- 联系电话
                       headimg VARCHAR(500) NOT NULL DEFAULT 'http://tvax4.sinaimg.cn/crop.0.0.480.480.180/768c39d5ly8fjje1d0teej20dc0dcq35.jpg', -- 用户头像
                       updatetime DATETIME NOT NULL, -- 更新时间
                       createtime DATETIME NOT NULL -- 创建时间
);

-- 插入管理员信息
INSERT INTO admins (account, name, pwd) VALUES
                                            ('admin1', 'Admin One', 'password1'), -- 示例管理员1
                                            ('admin2', 'Admin Two', 'password2'); -- 示例管理员2

-- 插入用户信息
INSERT INTO users (email, pwd, nickname, sex, recipient, address, phone, headimg, updatetime, createtime) VALUES
                                                                                                              ('user1@example.com', 'password1', 'User One', 1, 'John Doe', '123 Main St', '1234567890', 'http://example.com/user1.jpg', NOW(), NOW()), -- 用户1
                                                                                                              ('user2@example.com', 'password2', 'User Two', 2, 'Jane Smith', '456 Elm St', '0987654321', 'http://example.com/user2.jpg', NOW(), NOW()), -- 用户2
                                                                                                              ('user3@example.com', 'password3', 'User Three', 0, 'Alice Johnson', '789 Oak St', '5555555555', 'http://example.com/user3.jpg', NOW(), NOW()); -- 用户3

-- 插入商品类别信息
INSERT INTO types (name) VALUES
                             ('Electronics'), -- 电子产品
                             ('Clothing'), -- 服装
                             ('Books'); -- 图书

-- 插入商品信息
INSERT INTO goods (name, typeId, img, `desc`, updatetime, createtime) VALUES
                                                                          ('Smartphone', 1, 'http://example.com/smartphone.jpg', 'Latest smartphone with amazing features.', NOW(), NOW()), -- 商品1：智能手机
                                                                          ('T-Shirt', 2, 'http://example.com/tshirt.jpg', 'Comfortable cotton t-shirt.', NOW(), NOW()), -- 商品2：T恤
                                                                          ('Fiction Book', 3, 'http://example.com/book.jpg', 'Interesting fiction novel.', NOW(), NOW()); -- 商品3：小说

-- 插入商品规格信息
INSERT INTO goodsDetails (goodsId, specName, stockNum, unitPrice, updatetime, createtime) VALUES
                                                                                              (1, '64GB', 100, 699.99, NOW(), NOW()), -- 商品1规格：64GB
                                                                                              (1, '128GB', 50, 799.99, NOW(), NOW()), -- 商品1规格：128GB
                                                                                              (2, 'Size M', 200, 19.99, NOW(), NOW()), -- 商品2规格：M码
                                                                                              (2, 'Size L', 150, 19.99, NOW(), NOW()), -- 商品2规格：L码
                                                                                              (3, 'Paperback', 300, 9.99, NOW(), NOW()); -- 商品3规格：平装书

-- 插入订单信息
INSERT INTO orders (userId, goodsDetailId, goodsNum, amount, state, updatetime, createtime) VALUES
                                                                                                (1, 1, 2, 1399.98, 1, NOW(), NOW()), -- 用户1的订单
                                                                                                (2, 3, 1, 9.99, 0, NOW(), NOW()), -- 用户2的订单
                                                                                                (3, 4, 3, 59.97, 0, NOW(), NOW()); -- 用户3的订单

-- 插入商品评价信息
INSERT INTO comments (userId, goodsId, goodsDetailId, orderId, content, score, createtime) VALUES
                                                                                               (1, 1, 1, 1, 'Great smartphone! Highly recommend.', 5, NOW()), -- 用户1评价
                                                                                               (2, 2, 3, 2, 'The t-shirt is very comfortable.', 4, NOW()), -- 用户2评价
                                                                                               (3, 3, 5, 3, 'Interesting story, couldn\'t put it down.', 5, NOW()); -- 用户3评价

-- 插入留言信息
INSERT INTO messages (userId, goodsId, content, state, createtime) VALUES
                                                                       (1, 1, 'When will the next shipment arrive?', 0, NOW()), -- 用户1留言
                                                                       (2, 2, 'Can I return this item if it doesn\'t fit?', 0, NOW()); -- 用户2留言

-- 插入回复信息
INSERT INTO replies (messageId, content, createtime) VALUES
   */
