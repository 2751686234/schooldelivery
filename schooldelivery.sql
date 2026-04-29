/*
 Navicat Premium Dump SQL

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80045 (8.0.45)
 Source Host           : localhost:3306
 Source Schema         : schooldelivery

 Target Server Type    : MySQL
 Target Server Version : 80045 (8.0.45)
 File Encoding         : 65001

 Date: 21/04/2026 14:48:25
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for cart
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '购物车ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID（替换原food_id）',
  `shop_id` bigint NOT NULL COMMENT '商店ID',
  `num` int NULL DEFAULT 1 COMMENT '数量',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_goods`(`user_id` ASC, `goods_id` ASC) USING BTREE,
  INDEX `goods_id`(`goods_id` ASC) USING BTREE,
  INDEX `shop_id`(`shop_id` ASC) USING BTREE,
  CONSTRAINT `cart_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `cart_ibfk_2` FOREIGN KEY (`goods_id`) REFERENCES `goods` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `cart_ibfk_3` FOREIGN KEY (`shop_id`) REFERENCES `shop` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 79 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '购物车表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES (75, 29, 5, 1, 5, '2026-04-27 02:20:17');
INSERT INTO `cart` VALUES (76, 29, 7, 1, 5, '2026-04-27 02:20:19');
INSERT INTO `cart` VALUES (77, 29, 6, 1, 3, '2026-04-27 02:20:21');
INSERT INTO `cart` VALUES (78, 1, 5, 1, 1, '2026-04-27 14:02:21');

-- ----------------------------
-- Table structure for coupon
-- ----------------------------
DROP TABLE IF EXISTS `coupon`;
CREATE TABLE `coupon`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `shop_id` bigint NULL DEFAULT NULL,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `value` decimal(10, 2) NULL DEFAULT NULL,
  `count` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon
-- ----------------------------
INSERT INTO `coupon` VALUES (1, 1, '1', '满减券', 1.00, 1);
INSERT INTO `coupon` VALUES (2, 1, '2', '无门槛券', 1.00, 100);
INSERT INTO `coupon` VALUES (3, 1, '123', '满减券', 24.00, 59);

-- ----------------------------
-- Table structure for delivery
-- ----------------------------
DROP TABLE IF EXISTS `delivery`;
CREATE TABLE `delivery`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '配送ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `delivery_user_id` bigint NULL DEFAULT NULL COMMENT '配送员ID',
  `lng` double NULL DEFAULT NULL COMMENT '配送员经度',
  `lat` double NULL DEFAULT NULL COMMENT '配送员纬度',
  `status` int NULL DEFAULT 1 COMMENT '1-待配送 2-配送中 3-已送达',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '配送定位表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of delivery
-- ----------------------------
INSERT INTO `delivery` VALUES (1, 1, 3, 116.396428, 39.90923, 2, '2026-04-13 16:32:28');

-- ----------------------------
-- Table structure for discount
-- ----------------------------
DROP TABLE IF EXISTS `discount`;
CREATE TABLE `discount`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `shop_id` bigint NULL DEFAULT NULL,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `condition_price` decimal(10, 2) NULL DEFAULT NULL,
  `discount` decimal(10, 2) NULL DEFAULT NULL,
  `status` int NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of discount
-- ----------------------------
INSERT INTO `discount` VALUES (1, 1, '1', 1.00, 1.00, 0);
INSERT INTO `discount` VALUES (2, 1, '2', 100.00, 1.00, 1);

-- ----------------------------
-- Table structure for evaluate
-- ----------------------------
DROP TABLE IF EXISTS `evaluate`;
CREATE TABLE `evaluate`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '评价ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `shop_id` bigint NOT NULL COMMENT '商家ID',
  `score` int NULL DEFAULT NULL COMMENT '1-5分',
  `content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '评价内容',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '评价表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `shop_id` bigint NOT NULL COMMENT '商店ID（强绑定）',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `price` decimal(10, 2) NOT NULL COMMENT '商品价格',
  `stock` int NULL DEFAULT 999 COMMENT '库存',
  `status` int NULL DEFAULT 1 COMMENT '1-上架 0-下架',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品图片',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_shop_id`(`shop_id` ASC) USING BTREE,
  CONSTRAINT `goods_ibfk_1` FOREIGN KEY (`shop_id`) REFERENCES `shop` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods
-- ----------------------------
INSERT INTO `goods` VALUES (5, 1, '秦克敏', 10.00, 123, 0, 'http://localhost:8080/upload/3bebcdf8-7c61-4c95-8d7a-14aafac490d1.png', '2026-04-22 01:43:20', '2026-04-27 14:55:36');
INSERT INTO `goods` VALUES (6, 1, '哈基米', 1.00, 999, 1, 'http://localhost:8080/upload/c995f7ee-ec0b-418e-9ac4-40049f2d89b5.png', '2026-04-24 07:54:33', '2026-04-24 07:54:38');
INSERT INTO `goods` VALUES (7, 1, '123', 123.00, 999, 1, 'http://localhost:8080/upload/7b9c5e13-2227-4f5e-99df-a4e0b4bbd4c0.jpeg', '2026-04-24 10:12:50', '2026-04-24 10:12:50');
INSERT INTO `goods` VALUES (8, 1, '456', 100.00, 999, 1, 'http://localhost:8080/upload/cc0f9374-716c-4010-9452-4cff9be83746.png', '2026-04-24 10:59:54', '2026-04-27 02:43:14');
INSERT INTO `goods` VALUES (9, 1, '897', 12.00, 999, 1, 'http://localhost:8080/upload/6a3ef013-904d-49c2-bf73-6cbb98649d52.png', '2026-04-27 14:45:28', '2026-04-27 14:45:28');

-- ----------------------------
-- Table structure for log
-- ----------------------------
DROP TABLE IF EXISTS `log`;
CREATE TABLE `log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人账号',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作内容',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '操作日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of log
-- ----------------------------

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题',
  `image` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图片',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '详情内容',
  `type` int NOT NULL COMMENT '1轮播 2公告 3活动',
  `status` int NOT NULL DEFAULT 1 COMMENT '1显示 0隐藏',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (2, '123', 'http://localhost:8080/upload/d04692c3-db3b-4928-b8cd-5fcbc8197de2.jpeg', '123', 3, 1, '2026-04-24 11:08:22');
INSERT INTO `notice` VALUES (3, 'saffasf', 'http://localhost:8080/upload/5b2767f3-cecd-4594-b2d7-a03dc5ba973e.png', 'asfagahjfjhl', 2, 1, '2026-04-27 14:58:20');

-- ----------------------------
-- Table structure for order
-- ----------------------------
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '订单编号',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `shop_id` bigint NOT NULL COMMENT '商家ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '用户名',
  `shop_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商家名称',
  `total_price` decimal(10, 2) NOT NULL COMMENT '总价',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '收货地址',
  `status` int NULL DEFAULT 1 COMMENT '1-待接单 2-已接单 3-配送中 4-已完成 5-已取消',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `user_lng` double NULL DEFAULT NULL COMMENT '用户经度',
  `user_lat` double NULL DEFAULT NULL COMMENT '用户纬度',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '下单时间',
  `accept_time` datetime NULL DEFAULT NULL COMMENT '接单时间',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成/取消时间',
  `user_deleted` tinyint NULL DEFAULT 0 COMMENT '用户是否删除：0否 1是',
  `rider_id` bigint NULL DEFAULT NULL COMMENT '外卖员id',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_no`(`order_no` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order
-- ----------------------------
INSERT INTO `order` VALUES (14, '6ee77ee7bff1407ea50a228c5c783366', 29, 1, NULL, NULL, 40.00, '307', 4, '13112541254', NULL, NULL, '2026-04-23 20:53:00', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (15, 'f7d73fb6d5a04851a70274b6641ac44f', 1, 1, NULL, NULL, 50.00, '神人大学学生公寓1号楼', 4, '13112541254', NULL, NULL, '2026-04-22 20:53:19', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (16, '53fa60cb71004861a191e7a1e6834888', 29, 1, NULL, NULL, 80.00, '307', 4, '13112541254', NULL, NULL, '2026-04-24 00:10:22', NULL, NULL, 1, 3);
INSERT INTO `order` VALUES (17, '93ee61cb10a64b388c86dc959e225d8d', 29, 1, NULL, NULL, 30.00, '307', 4, '13112541254', NULL, NULL, '2026-04-24 00:12:57', NULL, NULL, 1, 3);
INSERT INTO `order` VALUES (18, '9d2113300ba442fabd01f76f540936e4', 1, 1, NULL, NULL, 40.00, '神人大学学生公寓1号楼', 4, '13112541254', NULL, NULL, '2026-04-24 01:28:18', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (19, 'fb8ddb93f44547f9944cb2694d89645a', 1, 1, NULL, NULL, 30.00, '神人大学学生公寓1号楼', 4, '13112541254', NULL, NULL, '2026-04-24 01:30:58', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (20, 'cd8022322ed246cd9b212f6c681b72bb', 29, 1, NULL, NULL, 40.00, '307', 4, '13112541254', NULL, NULL, '2026-04-24 02:04:03', NULL, NULL, 1, 3);
INSERT INTO `order` VALUES (21, '371ba0f8dd764d7c9aad209256e78234', 1, 1, NULL, NULL, 40.00, '天堂', 5, '13112541254', NULL, NULL, '2026-04-24 03:50:57', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (22, 'b7d60c5e9d904965bba4aeb121688e30', 1, 1, NULL, NULL, 50.00, '天堂', 2, '13112541254', NULL, NULL, '2026-04-24 07:52:58', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (23, '8eec5e9d0abe401ca9c2126303547cb6', 30, 1, NULL, NULL, 44.00, '天堂', 4, '14211541412', NULL, NULL, '2026-04-24 08:02:57', NULL, NULL, 1, 3);
INSERT INTO `order` VALUES (24, 'cc143650f630490da24acf4addd65a13', 29, 1, NULL, NULL, 40.00, '307', 4, '13112541254', NULL, NULL, '2026-04-24 10:11:35', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (25, 'a6daa1f9de0d40348e93d5d69d809ec2', 29, 1, NULL, NULL, 10.00, '307', 5, '13112541254', NULL, NULL, '2026-04-24 11:27:57', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (26, 'e326fc6299554037b956448a6dcd972e', 31, 1, NULL, NULL, 40.00, 'wertey', 4, '12315456', NULL, NULL, '2026-04-24 11:30:09', NULL, NULL, 0, 3);
INSERT INTO `order` VALUES (27, 'ed14db8fc9084043881c2f2adc118cb6', 1, 1, NULL, NULL, 40.00, '人间', 5, '13112541254', NULL, NULL, '2026-04-26 16:01:43', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (28, 'c8ac521d0bfb4d6d8de3fe421d27b76a', 29, 1, NULL, NULL, 50.00, '307', 2, '13112541254', NULL, NULL, '2026-04-27 01:42:17', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (29, '601870f927ab4b938fc73b92fa2eac60', 1, 1, NULL, NULL, 155.00, '人间', 2, '13112541254', NULL, NULL, '2026-04-27 02:01:03', NULL, NULL, 1, NULL);
INSERT INTO `order` VALUES (30, 'd072a2bf0cae44b1becf14137ff8e703', 29, 1, NULL, NULL, 658.00, '307', 2, '13112541254', NULL, NULL, '2026-04-27 02:21:18', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (31, 'beb0b4456d9f41a0b3cfbce6caab0f8e', 1, 1, NULL, NULL, 10.00, '人间', 2, '13112541254', NULL, NULL, '2026-04-27 14:02:24', NULL, NULL, 0, NULL);
INSERT INTO `order` VALUES (32, '4a686b498bc94fe6a6b0d0ef9826ab76', 29, 1, NULL, NULL, 668.00, '307', 2, '13112541254', NULL, NULL, '2026-04-27 14:38:54', NULL, NULL, 0, NULL);

-- ----------------------------
-- Table structure for order_goods
-- ----------------------------
DROP TABLE IF EXISTS `order_goods`;
CREATE TABLE `order_goods`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `order_id` bigint NOT NULL COMMENT '关联订单ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `goods_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `num` int NOT NULL COMMENT '购买数量',
  `price` decimal(10, 2) NOT NULL COMMENT '下单时单价',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单商品明细表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_goods
-- ----------------------------

-- ----------------------------
-- Table structure for order_item
-- ----------------------------
DROP TABLE IF EXISTS `order_item`;
CREATE TABLE `order_item`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '订单项ID',
  `order_id` bigint NOT NULL COMMENT '订单ID',
  `goods_id` bigint NOT NULL COMMENT '商品ID',
  `goods_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称（冗余，避免商品删除后订单无数据）',
  `price` decimal(10, 2) NOT NULL COMMENT '商品单价',
  `num` int NOT NULL COMMENT '购买数量',
  `subtotal` decimal(10, 2) NOT NULL COMMENT '小计（price*num）',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `order_id`(`order_id` ASC) USING BTREE,
  INDEX `goods_id`(`goods_id` ASC) USING BTREE,
  CONSTRAINT `order_item_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `order` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `order_item_ibfk_2` FOREIGN KEY (`goods_id`) REFERENCES `goods` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '订单项表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_item
-- ----------------------------
INSERT INTO `order_item` VALUES (1, 14, 5, '秦克敏', 10.00, 20, 200.00);

-- ----------------------------
-- Table structure for shop
-- ----------------------------
DROP TABLE IF EXISTS `shop`;
CREATE TABLE `shop`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '商家ID',
  `user_id` bigint NOT NULL COMMENT '关联的商家用户ID（user表id）',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商家名称',
  `logo` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商家Logo',
  `lng` double NULL DEFAULT NULL COMMENT '高德经度',
  `lat` double NULL DEFAULT NULL COMMENT '高德纬度',
  `status` int NULL DEFAULT 1 COMMENT '1-营业 0-停业',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '入驻时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商家表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shop
-- ----------------------------
INSERT INTO `shop` VALUES (1, 2, '圆头餐厅', '/upload/f62bd5ce-f2ca-42b5-8fe7-e7fc93f53d8e.png', 116.396428, 39.90923, 1, '2026-04-13 16:32:28');
INSERT INTO `shop` VALUES (5, 2, 'fags', '', 12, 56, 1, '2026-04-27 14:54:59');

-- ----------------------------
-- Table structure for shop_setting
-- ----------------------------
DROP TABLE IF EXISTS `shop_setting`;
CREATE TABLE `shop_setting`  (
  `shop_id` bigint NOT NULL,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `business_time` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `start_price` decimal(10, 2) NULL DEFAULT NULL,
  `delivery_fee` decimal(10, 2) NULL DEFAULT NULL,
  `delivery_range` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `auto_accept` int NULL DEFAULT NULL,
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`shop_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shop_setting
-- ----------------------------
INSERT INTO `shop_setting` VALUES (1, '圆头餐厅', '13112541254', '神人308铁北', '12:00-15:00', '超级大幅', 10.00, 2.00, '1000米', 0, '/upload/2b98b422-cf44-499d-b81a-14f3f2a4ad15.png');

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `platform_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '校园外卖平台',
  `logo` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '',
  `service_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '400-123-8888',
  `platform_rate` int NULL DEFAULT 15,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '校园外卖平台', '', '123-400-1234', 15);

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NULL DEFAULT NULL,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录/操作/数据',
  `content` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (1, 4, 'admin', '操作日志', '修改密码成功', '2026-04-24 06:14:06');
INSERT INTO `sys_log` VALUES (2, 2, 'shop', '操作日志', '修改密码成功', '2026-04-24 07:57:41');
INSERT INTO `sys_log` VALUES (3, 2, 'shop', '操作日志', '修改密码成功', '2026-04-24 07:58:11');
INSERT INTO `sys_log` VALUES (4, 4, 'admin', '操作日志', '修改密码成功', '2026-04-24 11:06:31');
INSERT INTO `sys_log` VALUES (5, 4, 'admin', '操作日志', '修改密码成功', '2026-04-27 14:59:55');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '账号',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '默认地址',
  `role` int NOT NULL COMMENT '角色：1-学生 2-商家 3-配送员 4-管理员',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` int NOT NULL DEFAULT 1 COMMENT '0禁用 1正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 35 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'student', '$2a$10$cDpP4WbrxT94ADLqMwePlep1o0OVWh/TNqJniaF4/u3fVk.6fW2Ce', '王五', '13112541254', 'asdasf', 1, '2026-04-13 16:32:28', 0);
INSERT INTO `user` VALUES (2, 'shop', '$2a$10$mVYd940ENL6m75mgtEqukOCQ.HCGRA5f.9dKmc9o0btbpzgnmiVRm', '商家店长', '13800138001', '校园一食堂', 2, '2026-04-13 16:32:28', 1);
INSERT INTO `user` VALUES (3, 'delivery', '$2a$10$cDpP4WbrxT94ADLqMwePlep1o0OVWh/TNqJniaF4/u3fVk.6fW2Ce', '配送员小李', '13800138002', '校园配送站', 3, '2026-04-13 16:32:28', 1);
INSERT INTO `user` VALUES (4, 'admin', '$2a$10$H4p2RFuikj6BPVch/3QeIuqr1ZKusLrJ.97k/WLH3jKEUy9AXfwtK', '系统管理员', '13800138003', '后台管理中心', 4, '2026-04-13 16:32:28', 1);
INSERT INTO `user` VALUES (29, 'wzz', '$2a$10$eWh3wCVMSLejLHSVtzYGl.P9RJmQdZGlmG/QnY8EQdIQdqgAd6G5S', '王泽仲', '13112541254', '307', 1, '2026-04-23 15:26:20', 1);
INSERT INTO `user` VALUES (30, 'long', '$2a$10$ZDw7DdzKsOPAzxtkJIrx2.SUJuaWp/0KB2AFdQYZD8u12S4NfWDga', '乃龙', '14211541412', '天堂', 1, '2026-04-24 08:02:39', 1);
INSERT INTO `user` VALUES (31, 'dxl', '$2a$10$dmsRyLLSUIE2ayZguH/kMuzwLNz7OA1vYngDC2yE6ubmDTpVTINBS', 'dxl', '12315456', 'wertey', 1, '2026-04-24 11:29:02', 1);
INSERT INTO `user` VALUES (32, '123', '$2a$10$GGhgaN9xO1.0OpUNaVgkluQRWY5mdhyXtOEFs0F0FoqweLPlu/PD.', '123', '1234274523705', '', 1, '2026-04-27 14:41:51', 1);
INSERT INTO `user` VALUES (34, '12345', '$2a$10$f7Nmxzxy.EkjhSFFHYmsz.pKjEEY1ZwKFFwkZ7/gczaBG/MBTYUiK', 'eaf', '123256', '', 1, '2026-04-27 14:43:28', 1);

-- ----------------------------
-- Table structure for user_shop_bind
-- ----------------------------
DROP TABLE IF EXISTS `user_shop_bind`;
CREATE TABLE `user_shop_bind`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '绑定ID',
  `user_id` bigint NOT NULL COMMENT '商家用户ID（role=2）',
  `shop_id` bigint NOT NULL COMMENT '商店ID',
  `is_default` tinyint NULL DEFAULT 1 COMMENT '是否默认商店（1-是 0-否）',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '绑定时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_shop`(`user_id` ASC, `shop_id` ASC) USING BTREE,
  INDEX `shop_id`(`shop_id` ASC) USING BTREE,
  CONSTRAINT `user_shop_bind_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `user_shop_bind_ibfk_2` FOREIGN KEY (`shop_id`) REFERENCES `shop` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商家-商店绑定表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_shop_bind
-- ----------------------------
INSERT INTO `user_shop_bind` VALUES (1, 2, 1, 1, '2026-04-21 23:50:48');

-- ----------------------------
-- Table structure for user_stats
-- ----------------------------
DROP TABLE IF EXISTS `user_stats`;
CREATE TABLE `user_stats`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `user_id` bigint NULL DEFAULT NULL,
  `order_count` int NULL DEFAULT 0,
  `total_spend` decimal(10, 2) NULL DEFAULT 0.00,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_stats
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
