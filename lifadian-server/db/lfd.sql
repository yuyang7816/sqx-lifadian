/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80409
 Source Host           : localhost:3306
 Source Schema         : lifadian

 Target Server Type    : MySQL
 Target Server Version : 80409
 File Encoding         : 65001

 Date: 20/11/2026 15:21:07
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for app
-- ----------------------------
DROP TABLE IF EXISTS `app`;
CREATE TABLE `app`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `android_wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `create_at` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `des` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `ios_version` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `ios_wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `method` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `version` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of app
-- ----------------------------

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '名称',
  `image_url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片地址',
  `classify` int(0) NULL DEFAULT NULL COMMENT '分类1banner图 2金刚区分类',
  `url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '跳转地址 ',
  `sort` int(0) NULL DEFAULT NULL COMMENT '顺序',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '描述',
  `state` int(0) NULL DEFAULT NULL COMMENT '状态1正常 2隐藏',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'banner' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (1, '首页banner', 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/08/3ad37608035ceddfcef1c8bc40dc7a08.png', 1, '1', 1, '1', 1, '2025-09-08 11:03:50', NULL);
INSERT INTO `banner` VALUES (2, '轮播图1', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/11/05/429beafbef430735c19d3dff8c0544c9.jpeg', 1, NULL, NULL, NULL, 1, '2025-11-05 15:14:23', NULL);
INSERT INTO `banner` VALUES (3, '分类1', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/11/755c4565facbeab4a54ffd3f314ffdbe.png', 2, NULL, NULL, NULL, 1, '2025-12-11 17:36:05', NULL);

-- ----------------------------
-- Table structure for cancel_account
-- ----------------------------
DROP TABLE IF EXISTS `cancel_account`;
CREATE TABLE `cancel_account`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '内容',
  `status` int(0) NOT NULL COMMENT '状态: 1申请中 2已注销 3撤销申请',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户注销申请' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cancel_account
-- ----------------------------

-- ----------------------------
-- Table structure for chat_content
-- ----------------------------
DROP TABLE IF EXISTS `chat_content`;
CREATE TABLE `chat_content`  (
  `chat_content_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '聊天内容id',
  `chat_conversation_id` int(0) NULL DEFAULT NULL COMMENT '聊天会话id',
  `content` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '内容',
  `message_type` int(0) NULL DEFAULT NULL COMMENT '类型 1文字 2图片 3语音',
  `width` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片宽度',
  `height` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '图片高度',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '发送用户id',
  `status` int(0) NULL DEFAULT NULL COMMENT '0未读 1已读',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '发送时间',
  `voice_length` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_content
-- ----------------------------

-- ----------------------------
-- Table structure for chat_conversation
-- ----------------------------
DROP TABLE IF EXISTS `chat_conversation`;
CREATE TABLE `chat_conversation`  (
  `chat_conversation_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '聊天会话id',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '发送用户id',
  `focused_user_id` int(0) NULL DEFAULT NULL COMMENT '接受用户id',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '状态',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `is_send_msg` int(0) NULL DEFAULT NULL,
  `is_wx_msg` int(0) NULL DEFAULT NULL,
  PRIMARY KEY (`chat_conversation_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chat_conversation
-- ----------------------------

-- ----------------------------
-- Table structure for chats
-- ----------------------------
DROP TABLE IF EXISTS `chats`;
CREATE TABLE `chats`  (
  `chat_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '会话id',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `user_count` int(0) NULL DEFAULT 0 COMMENT '用户未读条数',
  `user_count2` int(0) NULL DEFAULT 0 COMMENT '好友未读条数',
  `user_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户头像',
  `user_head2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '好友头像',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(0) NULL DEFAULT NULL COMMENT '好友id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户昵称',
  `user_name2` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '好友昵称',
  `store_count` int(0) NULL DEFAULT 0 COMMENT '后台未读条数',
  `store_head` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '后台头像',
  `store_id` bigint(0) NULL DEFAULT NULL COMMENT '总后台id(总后台传0',
  `store_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商户昵称',
  PRIMARY KEY (`chat_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '聊天会话' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats
-- ----------------------------

-- ----------------------------
-- Table structure for chats_content
-- ----------------------------
DROP TABLE IF EXISTS `chats_content`;
CREATE TABLE `chats_content`  (
  `chat_content_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '会话内容id',
  `chat_id` bigint(0) NULL DEFAULT NULL COMMENT '会话Id',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '聊天内容',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  `send_type` bigint(0) NULL DEFAULT NULL COMMENT '消息来源（1用户消息 2好友消息）',
  `status` int(0) NULL DEFAULT 1 COMMENT '是否已读(1未读 2已读)',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型（1文字 2图片 3链接）',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `user_id2` bigint(0) NULL DEFAULT NULL COMMENT '好友id',
  `store_id` bigint(0) NULL DEFAULT NULL COMMENT '后台id（总后台传0）',
  PRIMARY KEY (`chat_content_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '聊天会话内容' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of chats_content
-- ----------------------------

-- ----------------------------
-- Table structure for common_info
-- ----------------------------
DROP TABLE IF EXISTS `common_info`;
CREATE TABLE `common_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '配置文件id',
  `create_at` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `max` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `min` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '配置文件名称',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型',
  `value` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '值',
  `condition_from` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '分类',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 856 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of common_info
-- ----------------------------
INSERT INTO `common_info` VALUES (1, '2023-07-18 09:40:54', NULL, '客服二维码', 1, '', 'xitong');
INSERT INTO `common_info` VALUES (2, '2020-02-21 21:17:17', NULL, '公众号二维码', 2, '', 'xitong');
INSERT INTO `common_info` VALUES (6, '2020-07-09 17:59:45', NULL, '微信公众号APPID	', 5, '', 'weixin');
INSERT INTO `common_info` VALUES (7, '2021-03-15 21:16:30', NULL, '短信签名', 6, '', 'duanxin');
INSERT INTO `common_info` VALUES (16, '2020-02-25 20:43:38', NULL, '微信公众号秘钥	', 21, '', 'weixin');
INSERT INTO `common_info` VALUES (17, '2020-02-25 20:43:59', NULL, '公众号Token', 16, '', 'weixin');
INSERT INTO `common_info` VALUES (18, '2020-02-25 20:44:15', NULL, '公众号EncodingAESKey	', 17, '', 'weixin');
INSERT INTO `common_info` VALUES (20, '2023-07-17 15:26:13', NULL, '后台管理平台域名配置	', 20, '', 'xitong');
INSERT INTO `common_info` VALUES (21, '2023-07-07 13:32:18', NULL, 'h5服务域名配置	', 19, '', 'xitong');
INSERT INTO `common_info` VALUES (22, '2020-07-27 15:17:00', NULL, '短信服务商（1 腾讯云  2阿里云  3短信宝）', 79, '', 'duanxin');
INSERT INTO `common_info` VALUES (23, '2022-03-20 15:08:22', NULL, '后台服务名称	', 12, '', 'xitong');
INSERT INTO `common_info` VALUES (27, '2020-03-09 20:46:10', NULL, '通用APP下载地址	', 25, '', 'xitong');
INSERT INTO `common_info` VALUES (33, '2021-03-15 21:19:27', NULL, '腾讯云短信clientId	', 31, '', 'duanxin');
INSERT INTO `common_info` VALUES (34, '2020-03-28 00:47:00', NULL, '腾讯云短信clientSecret	', 32, '', 'duanxin');
INSERT INTO `common_info` VALUES (44, '2022-03-10 20:38:21', NULL, '客服微信号', 44, '', 'xitong');
INSERT INTO `common_info` VALUES (47, '2022-01-22 20:52:42', NULL, '微信小程序APPID', 45, '', 'weixin');
INSERT INTO `common_info` VALUES (48, '2022-01-22 20:52:48', NULL, '微信小程序秘钥', 46, '', 'weixin');
INSERT INTO `common_info` VALUES (51, '2020-03-29 00:21:00', NULL, '分享安卓下载地址', 49, '', 'xitong');
INSERT INTO `common_info` VALUES (52, '2020-03-29 00:21:00', NULL, '分享苹果下载地址', 50, '', 'xitong');
INSERT INTO `common_info` VALUES (58, '2020-03-29 00:21:00', NULL, '开启微信登录', 53, '', 'kaiguan');
INSERT INTO `common_info` VALUES (69, '2020-06-04 16:34:00', NULL, 'APP消息推送PushAppKey', 60, '', 'push');
INSERT INTO `common_info` VALUES (70, '2020-06-04 16:34:00', NULL, 'APP消息推送PushAppId', 61, '', 'push');
INSERT INTO `common_info` VALUES (71, '2020-06-04 16:34:00', NULL, 'APP消息推送PushMasterSecret', 62, '', 'push');
INSERT INTO `common_info` VALUES (72, '2020-06-04 16:34:00', NULL, '企业支付宝APPID', 63, '', 'zhifubao');
INSERT INTO `common_info` VALUES (73, '2020-06-04 16:34:00', NULL, '企业支付宝公钥', 64, '', 'zhifubaos');
INSERT INTO `common_info` VALUES (74, '2020-06-04 16:34:00', NULL, '企业支付宝商户秘钥', 65, '', 'zhifubao');
INSERT INTO `common_info` VALUES (77, '2021-03-15 21:22:30', NULL, '文件上传阿里云Endpoint', 68, '', 'oss');
INSERT INTO `common_info` VALUES (78, '2021-03-15 21:22:38', NULL, '文件上传阿里云账号accessKeyId', 69, '', 'oss');
INSERT INTO `common_info` VALUES (79, '2021-03-15 21:22:46', NULL, '文件上传阿里云账号accessKeySecret', 70, '', 'oss');
INSERT INTO `common_info` VALUES (80, '2021-03-15 21:22:53', NULL, '文件上传阿里云Bucket名称', 71, '', 'oss');
INSERT INTO `common_info` VALUES (81, '2021-03-15 21:23:00', NULL, '文件上传阿里云Bucket域名', 72, '', 'oss');
INSERT INTO `common_info` VALUES (83, '2020-07-27 15:17:00', NULL, '微信APPappId', 74, '', 'weixin');
INSERT INTO `common_info` VALUES (84, '2020-07-27 15:17:00', NULL, '微信商户key', 75, '', 'weixins');
INSERT INTO `common_info` VALUES (85, '2020-07-27 15:17:00', NULL, '微信商户号mchId', 76, '', 'weixin');
INSERT INTO `common_info` VALUES (96, '2020-07-27 15:17:00', NULL, '阿里云登陆或注册模板code（开启阿里云短信必须配置）', 80, '', 'duanxin');
INSERT INTO `common_info` VALUES (97, '2020-07-27 15:17:00', NULL, '阿里云找回密码模板code（开启阿里云短信必须配置）', 81, '', 'duanxin');
INSERT INTO `common_info` VALUES (98, '2020-07-27 15:17:00', NULL, '阿里云绑定手机号模板code（开启阿里云短信必须配置）', 82, '', 'duanxin');
INSERT INTO `common_info` VALUES (99, '2020-07-27 15:17:00', NULL, '阿里云短信accessKeyId', 83, '', 'duanxin');
INSERT INTO `common_info` VALUES (100, '2020-07-27 15:17:00', NULL, '阿里云短信accessSecret', 84, '', 'duanxin');
INSERT INTO `common_info` VALUES (102, '2022-04-21 19:40:07', NULL, '转账方式 1支付宝证书  2支付宝秘钥 3手动', 98, '', 'zhifubao');
INSERT INTO `common_info` VALUES (108, '2023-07-14 16:40:21', NULL, '公众号是否自动登录', 108, '', 'kaiguans');
INSERT INTO `common_info` VALUES (118, '2020-07-27 15:17:00', NULL, '邀请推广内容', 101, '', 'xitongs');
INSERT INTO `common_info` VALUES (120, '2020-07-27 15:17:00', NULL, '邀请微信分享内容', 103, '', 'xitongs');
INSERT INTO `common_info` VALUES (130, '2020-11-04 10:31:40', NULL, '提现最低额度', 112, '', 'fuwufei');
INSERT INTO `common_info` VALUES (134, '2023-07-07 15:28:39', NULL, '海报邀请语', 116, '', 'xitong');
INSERT INTO `common_info` VALUES (154, '2023-07-18 10:03:34', NULL, '是否开启APP微信分享', 136, '', 'kaiguan');
INSERT INTO `common_info` VALUES (159, '2021-11-02 14:53:27', NULL, 'H5推广是否分享APP下载页面', 141, '', 'kaiguan');
INSERT INTO `common_info` VALUES (170, '2022-03-17 18:03:01', NULL, '提现手续费（用户提现时候的手续费，可以作为平台服务费使用，设置0.3就是百分之30，举例提现100服务费30，到账70）', 152, '', 'fuwufei');
INSERT INTO `common_info` VALUES (171, '2021-09-06 16:19:51', NULL, '最高提现金额', 153, '', 'fuwufei');
INSERT INTO `common_info` VALUES (172, '2022-06-21 15:29:05', NULL, '提现金币比例', 154, '', 'fuwufei');
INSERT INTO `common_info` VALUES (182, '2022-03-20 15:06:28', NULL, '短信宝用户名', 164, '', 'duanxin');
INSERT INTO `common_info` VALUES (183, '2022-03-20 15:06:40', NULL, '短信宝密码', 165, '', 'duanxin');
INSERT INTO `common_info` VALUES (200, '2021-07-19 11:32:12', NULL, '帮助中心', 175, '', 'xieyi');
INSERT INTO `common_info` VALUES (201, '2022-04-18 14:05:03', NULL, '隐私政策', 176, '', 'xieyi');
INSERT INTO `common_info` VALUES (202, '2021-08-14 19:09:54', NULL, '注册协议', 177, '', 'xieyi');
INSERT INTO `common_info` VALUES (203, '2021-08-14 19:09:54', NULL, '关于我们', 187, '', 'xieyi');
INSERT INTO `common_info` VALUES (204, '2023-07-18 09:36:04', NULL, '登录是否获取手机号', 188, '', 'kaiguan');
INSERT INTO `common_info` VALUES (217, '2020-07-27 15:17:00', NULL, '腾讯地图key', 217, '', 'xitong');
INSERT INTO `common_info` VALUES (234, '2020-11-04 10:31:40', NULL, '上传方式 1阿里云oss  2本地', 234, '', 'oss');
INSERT INTO `common_info` VALUES (236, '2020-11-04 10:31:40', NULL, '退款微信通知', 236, '', 'weixin');
INSERT INTO `common_info` VALUES (240, '2020-11-04 10:31:40', NULL, '微信消息通知模版', 240, '', 'weixin');
INSERT INTO `common_info` VALUES (241, '2020-11-04 10:31:40', NULL, '超时几分钟短信通知', 241, '', 'xitong');
INSERT INTO `common_info` VALUES (242, '2020-11-04 10:31:40', NULL, '几条未读短信通知', 242, '', 'xitong');
INSERT INTO `common_info` VALUES (243, '2020-11-04 10:31:40', NULL, '是否开启微信提现', 243, '', 'kaiguan');
INSERT INTO `common_info` VALUES (244, '2021-12-22 10:11:36', NULL, '微信提现方式 1自动 2手动', 244, '', 'xitong');
INSERT INTO `common_info` VALUES (245, '2020-11-04 10:31:40', NULL, '是否开启支付宝提现', 245, '', 'kaiguan');
INSERT INTO `common_info` VALUES (246, '2020-10-28 16:57:07', NULL, '微信证书地址', 201, '', 'weixin');
INSERT INTO `common_info` VALUES (257, '2020-11-04 10:31:40', NULL, '身份验证SecretID', 257, '', 'xitong');
INSERT INTO `common_info` VALUES (258, '2020-11-04 10:31:40', NULL, '身份验证SecretKey', 258, '', 'xitong');
INSERT INTO `common_info` VALUES (259, '2020-11-04 10:31:40', NULL, '身份验证实例ID', 259, '', 'xitong');
INSERT INTO `common_info` VALUES (262, '2022-05-26 21:31:52', NULL, '小程序是否上架', 262, '', 'kaiguan');
INSERT INTO `common_info` VALUES (276, '2023-07-13 16:32:33', NULL, '推广文案', 276, '', 'xitong');
INSERT INTO `common_info` VALUES (289, '2023-07-13 16:29:40', NULL, '推广图片', 289, '', 'image');
INSERT INTO `common_info` VALUES (290, '2023-07-10 10:32:30', NULL, '关键词过滤', 290, '', 'xitong');
INSERT INTO `common_info` VALUES (291, '2023-07-10 10:36:08', NULL, '聊天警告文字提醒', 291, '', 'xitong');
INSERT INTO `common_info` VALUES (292, '2023-07-10 17:31:30', NULL, '审核状态通知', 292, '', 'weixin');
INSERT INTO `common_info` VALUES (293, '2023-07-10 17:31:30', NULL, '用户注销协议', 293, '', 'xieyi');
INSERT INTO `common_info` VALUES (294, '2023-07-11 13:32:12', NULL, 'vip到期提醒', 294, '', 'weixin');
INSERT INTO `common_info` VALUES (295, '2023-07-11 13:32:12', NULL, 'vip到期提前几天提醒', 295, '', 'weixin');
INSERT INTO `common_info` VALUES (296, '2023-07-18 10:09:35', NULL, '客服类型(1:电话，2:企业微信，3:客服二维码)', 296, '', 'xitong');
INSERT INTO `common_info` VALUES (297, '2023-07-11 16:07:32', NULL, '企业微信客服APPID\r\n', 297, '', 'xitong');
INSERT INTO `common_info` VALUES (298, '2023-07-11 16:04:28', NULL, '客服电话', 298, '', 'xitong');
INSERT INTO `common_info` VALUES (300, '2023-07-11 16:07:27', NULL, '企业客户链接', 300, '', 'xitong');
INSERT INTO `common_info` VALUES (301, '2023-07-18 09:29:42', NULL, '小程序上线开关1', 301, '', 'kaiguan');
INSERT INTO `common_info` VALUES (302, '2023-07-18 09:29:40', NULL, '小程序上线开关2', 302, '', 'kaiguan');
INSERT INTO `common_info` VALUES (303, '2023-07-12 09:42:00', NULL, '是否开启分佣提成', 303, '', 'kaiguan');
INSERT INTO `common_info` VALUES (304, '2023-07-12 09:42:00', NULL, '一级佣金', 304, '', 'fuwufei');
INSERT INTO `common_info` VALUES (305, '2023-07-14 15:09:03', NULL, '二级佣金', 305, '', 'fuwufei');
INSERT INTO `common_info` VALUES (306, '2023-07-13 17:50:00', NULL, '新人赠送vip天数(0表示不赠送)', 306, '', 'xitong');
INSERT INTO `common_info` VALUES (309, '2023-07-17 15:23:54', NULL, '用户小程序名称配置', 309, '', 'xitong');
INSERT INTO `common_info` VALUES (310, '2023-12-28 10:02:37', NULL, '拼团有效时间（单位:分钟）', 310, '', 'xitong');
INSERT INTO `common_info` VALUES (311, '2023-12-28 14:24:56', NULL, '会员购买课程和资料的折扣比例（0.1表示1折）', 311, '', 'xitong');
INSERT INTO `common_info` VALUES (414, '2023-07-26 16:27:15', NULL, '地图方式 1腾讯 2天地图 3谷歌地图', 414, '', 'xitong');
INSERT INTO `common_info` VALUES (415, '2023-07-26 16:27:15', NULL, '天地图key', 415, '', 'xitong');
INSERT INTO `common_info` VALUES (417, '2024-07-03 09:09:54', NULL, '会员充值协议', 417, '', 'xieyi');
INSERT INTO `common_info` VALUES (418, '2024-07-03 10:31:54', NULL, '使用服务规则', 418, '', 'xieyi');
INSERT INTO `common_info` VALUES (419, '2024-08-02 10:41:12', NULL, '智能模考时间限制(单位：分钟)', 419, '', 'xitong');
INSERT INTO `common_info` VALUES (420, '2024-08-19 15:12:25', NULL, '是否开启敏感词过滤', 420, '', 'kaiguan');
INSERT INTO `common_info` VALUES (421, '2024-08-19 11:05:50', NULL, '百度云apiKey', 421, '', 'xitong');
INSERT INTO `common_info` VALUES (422, '2023-08-19 11:05:50', NULL, '百度云secretKey', 422, '', 'xitong');
INSERT INTO `common_info` VALUES (432, '2024-09-19 09:48:08', NULL, 'paypal支付失败回调地址', 432, '', 'xitong');
INSERT INTO `common_info` VALUES (433, '2024-09-19 09:47:34', NULL, 'paypal支付成功回调地址', 433, '', 'xitong');
INSERT INTO `common_info` VALUES (434, '2024-09-19 09:48:23', NULL, 'paypal支付环境（live表示生产，sandbox表示沙盒）', 434, '', 'xitong');
INSERT INTO `common_info` VALUES (435, '2024-09-19 09:49:50', NULL, 'paypal支付clientSecret', 435, '', 'xitong');
INSERT INTO `common_info` VALUES (436, '2024-09-19 09:51:36', NULL, 'paypal支付clientId', 436, '', 'xitong');
INSERT INTO `common_info` VALUES (437, '2024-09-19 09:53:08', NULL, 'paypal支付成功跳转地址', 437, '', 'xitong');
INSERT INTO `common_info` VALUES (438, '2024-09-19 09:53:31', NULL, 'paypal支付失败跳转地址', 438, '', 'xitong');
INSERT INTO `common_info` VALUES (439, '2024-09-19 09:55:58', NULL, 'stripe回调验证签名', 439, '', 'xitong');
INSERT INTO `common_info` VALUES (440, '2024-09-19 09:56:32', NULL, 'stripe支付公钥', 440, '', 'xitong');
INSERT INTO `common_info` VALUES (441, '2024-09-19 09:57:01', NULL, 'stripe支付秘钥', 441, '', 'xitong');
INSERT INTO `common_info` VALUES (442, '2024-09-19 09:57:28', NULL, 'stripe支付成功跳转地址', 442, '', 'xitong');
INSERT INTO `common_info` VALUES (443, '2024-09-19 09:58:45', NULL, 'stripe支付失败跳转地址', 443, '', 'xitong');
INSERT INTO `common_info` VALUES (811, '2024-03-12 11:18:39', NULL, '网易163邮箱服务', 811, '', 'xitong');
INSERT INTO `common_info` VALUES (812, '2024-03-12 11:19:21', NULL, '网易发送信息邮箱', 812, '', 'xitong');
INSERT INTO `common_info` VALUES (813, '2024-03-12 11:19:44', NULL, '网易163邮箱端口号', 813, '', 'xitong');
INSERT INTO `common_info` VALUES (814, '2024-03-12 11:19:59', NULL, '网易163邮箱授权码', 814, '', 'xitong');
INSERT INTO `common_info` VALUES (850, '2024-03-07 19:54:56', NULL, '是否开启活动ai审核', 850, '', 'kaiguan');
INSERT INTO `common_info` VALUES (851, '2024-09-23 15:39:18', NULL, '默认租车合同地址', 851, '', 'xitong');
INSERT INTO `common_info` VALUES (852, '2024-09-24 11:19:47', NULL, '官方邀请码', 88, '', NULL);
INSERT INTO `common_info` VALUES (853, '2024-10-17 16:40:21', NULL, '代理商初始授权次数', 853, '', 'xitong');
INSERT INTO `common_info` VALUES (854, '2024-10-22 13:05:15', NULL, '代理商到期前几天发送提醒', 854, '', 'xitong');
INSERT INTO `common_info` VALUES (855, '2024-10-22 13:06:02', NULL, '代理商到期提醒的短信内容', 855, '', 'xitong');

-- ----------------------------
-- Table structure for coupon
-- ----------------------------
DROP TABLE IF EXISTS `coupon`;
CREATE TABLE `coupon`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券名称',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '优惠券图片',
  `expire_day` int(0) NULL DEFAULT NULL COMMENT '有效期天数',
  `min_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '优惠券' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon
-- ----------------------------
INSERT INTO `coupon` VALUES (10, '满200可用', '1.png', 30, 200.00, 50.00, '2025-07-09 14:43:56', NULL);
INSERT INTO `coupon` VALUES (11, '满100可用', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/90b1164f37f51f10c92959c2e8f9cb01.png', 30, 100.00, 10.00, '2025-07-09 14:45:59', '2026-02-25 14:47:19');
INSERT INTO `coupon` VALUES (13, '新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/02/28/75a276b0-4baf-46ab-837c-bdd334b8fb7c.jpg', 1, 10.00, 5.00, '2026-02-28 10:29:57', NULL);

-- ----------------------------
-- Table structure for evaluate
-- ----------------------------
DROP TABLE IF EXISTS `evaluate`;
CREATE TABLE `evaluate`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `order_id` bigint(0) NOT NULL COMMENT '订单id',
  `rate` int(0) NULL DEFAULT NULL COMMENT '评分',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '评价内容',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '评价图片 逗号分割',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '评价' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for feedback
-- ----------------------------
DROP TABLE IF EXISTS `feedback`;
CREATE TABLE `feedback`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `opinion` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '意见',
  `contact` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '联系方式',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '意见反馈' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of feedback
-- ----------------------------

-- ----------------------------
-- Table structure for help_classify
-- ----------------------------
DROP TABLE IF EXISTS `help_classify`;
CREATE TABLE `help_classify`  (
  `help_classify_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '帮助中心分类',
  `help_classify_name` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '分类名称',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `parent_id` int(0) NULL DEFAULT NULL COMMENT '上级id',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_classify_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_classify
-- ----------------------------
INSERT INTO `help_classify` VALUES (2, '小程序', 1, 0, '2020-12-12 12:12:12');
INSERT INTO `help_classify` VALUES (3, '活动报名', 2, 0, '2020-12-12 12:12:12');
INSERT INTO `help_classify` VALUES (5, '陪玩规则', 3, NULL, '2022-06-07');

-- ----------------------------
-- Table structure for help_word
-- ----------------------------
DROP TABLE IF EXISTS `help_word`;
CREATE TABLE `help_word`  (
  `help_word_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '帮助文档id',
  `help_word_title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '帮助标题',
  `help_word_content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '帮助文档内容',
  `help_classify_id` int(0) NULL DEFAULT NULL COMMENT '帮助分类id',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`help_word_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_word
-- ----------------------------
INSERT INTO `help_word` VALUES (1, '为什么提示不支持打开非业务域名', '<p>因为所以科学道理</p>', 2, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (2, '文件类课间如何保存', '不知道', 2, 2, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (3, '已报名的活动可以取消吗', '可以，需要扣除百分之20', 3, 1, '2020-12-12 12:12:12');
INSERT INTO `help_word` VALUES (6, '规则，请查看', '<p>规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看规则，请查看</p>', 5, 0, '2022-06-07');

-- ----------------------------
-- Table structure for lf_appointment
-- ----------------------------
DROP TABLE IF EXISTS `lf_appointment`;
CREATE TABLE `lf_appointment`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户ID',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  `hairdresser_id` bigint(0) NULL DEFAULT NULL COMMENT '发型师ID',
  `item_id` bigint(0) NULL DEFAULT NULL COMMENT '服务项目ID',
  `time_period_id` bigint(0) NULL DEFAULT NULL COMMENT '时间段ID',
  `appointment_date` date NULL DEFAULT NULL COMMENT '预约日期',
  `status` int(0) NULL DEFAULT NULL COMMENT '预约状态 1: 正常 2: 取消 3: 待支付',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `verify_time` datetime(0) NULL DEFAULT NULL COMMENT '核销时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 143 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '预约时间' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_appointment
-- ----------------------------

-- ----------------------------
-- Table structure for lf_card
-- ----------------------------
DROP TABLE IF EXISTS `lf_card`;
CREATE TABLE `lf_card`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '名称',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '封面图',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'u礼卡' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_card
-- ----------------------------
INSERT INTO `lf_card` VALUES (2, '优剪，为你而来', 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/08/a74f46359278d25ce2942b3bdaed92f1.png', '2025-07-09 14:40:50', NULL);
INSERT INTO `lf_card` VALUES (3, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', '2025-12-10 09:49:09', NULL);

-- ----------------------------
-- Table structure for lf_card_value
-- ----------------------------
DROP TABLE IF EXISTS `lf_card_value`;
CREATE TABLE `lf_card_value`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `card_id` bigint(0) NOT NULL COMMENT 'u礼卡id',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '价格',
  `face_value` decimal(10, 2) NULL DEFAULT NULL COMMENT '面值',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'u礼卡规格' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_card_value
-- ----------------------------
INSERT INTO `lf_card_value` VALUES (1, 2, 90.00, 100.00);
INSERT INTO `lf_card_value` VALUES (2, 2, 180.00, 200.00);
INSERT INTO `lf_card_value` VALUES (3, 2, 270.00, 300.00);
INSERT INTO `lf_card_value` VALUES (5, 3, 100.00, 150.00);
INSERT INTO `lf_card_value` VALUES (6, 3, 500.00, 800.00);
INSERT INTO `lf_card_value` VALUES (7, 3, 800.00, 1500.00);

-- ----------------------------
-- Table structure for lf_hairdresser
-- ----------------------------
DROP TABLE IF EXISTS `lf_hairdresser`;
CREATE TABLE `lf_hairdresser`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户ID',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '发型师展示图片',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '发型师名称',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '发型师简介',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `tag` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标签 逗号分隔',
  `status` int(0) NULL DEFAULT NULL COMMENT '发型师状态 0: 正常 1: 请假 2: 禁用',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '发型师信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_hairdresser
-- ----------------------------
INSERT INTO `lf_hairdresser` VALUES (1, NULL, 1, 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/09/a16ea1d1e5654b146c5a71d638a78cd2.png', '韩氏二剪刀', 'hst', '12312341234', '6,66,666', 0, '2025-07-09 13:43:09', '2025-12-11 14:09:14');
INSERT INTO `lf_hairdresser` VALUES (3, NULL, 1, 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/09/8d526574c7ac33674f823a16cdf73a4b.png', 'toni', 'rrrrrrrrrrrrrrrrrrrr', '12312341234', '店长,专业', 3, '2025-12-09 16:57:18', '2026-02-10 06:12:00');
INSERT INTO `lf_hairdresser` VALUES (8, 24, 5, NULL, '托尼', '专注烫染，好评超高回头客超多，', '13800000009', '4年经验,专注烫染,好评超高', 0, '2026-01-30 15:04:13', '2026-02-28 08:53:17');
INSERT INTO `lf_hairdresser` VALUES (11, 19, NULL, 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/2bc664dad794ad076a5dec581d226a0c.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/25a734a14eeef20432819ae310fbe7d0.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/d8d2c9a28e9319563eda31af03589899.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/33adaaf114894c63885ad6c6a17f45db.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/02d54f9b7c022f25f232f90b18d59492.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/6e78daffa5fe34b386679b1f59ba5508.jpg', '哈哈', '擅长女士剪发染发烫发', '13800000007', NULL, 0, '2026-02-26 14:11:42', '2026-02-26 06:11:41');
INSERT INTO `lf_hairdresser` VALUES (12, 28, 7, NULL, '何主理', '技术高超，审美在线，需预约，特级理发师。', '13800000002', '技术好,审美在线', 0, '2026-02-26 14:32:28', '2026-02-26 18:09:14');
INSERT INTO `lf_hairdresser` VALUES (13, 31, NULL, 'https://lfd.xianmaxiong.com/upload/2026/03/02/cc6dbdbd-784b-467c-99d1-3be8dfc4d858.jpg,https://lfd.xianmaxiong.com/upload/2026/03/02/5d50b87e-ac4e-493f-9939-4a0a69ddfb44.jpg', '锵锵锵', '爱美，爱理发。', '13800000006', NULL, 0, '2026-03-02 18:12:56', '2026-03-02 18:12:55');
INSERT INTO `lf_hairdresser` VALUES (14, 27, NULL, 'https://lfd.xianmaxiong.com/upload/2026/02/26/bdc02a13-bb4a-429e-aedf-3cb3c24820e6.png,https://lfd.xianmaxiong.com/upload/2026/02/26/846a8d91-22b8-4f37-a12b-255f2551cd27.png,https://lfd.xianmaxiong.com/upload/2026/02/26/517a4b1c-966e-4e0c-9c46-0997e2eb368f.png,https://lfd.xianmaxiong.com/upload/2026/02/26/40f606cd-ca23-46bd-b2c2-cab83ea737ab.png,https://lfd.xianmaxiong.com/upload/2026/02/26/8f63a0a1-c3c0-4763-8beb-dfb245dc2ccb.png,https://lfd.xianmaxiong.com/upload/2026/02/26/37864b33-b618-4fbd-aaf0-c58dc270611f.png,https://lfd.xianmaxiong.com/upload/2026/02/26/0df0ff04-2c5f-48d2-ae0c-fb265a3696ed.png', '陈欢', '我做理发师10年啦', '13800000001', NULL, 0, '2026-05-14 15:36:42', '2026-05-14 15:36:41');

-- ----------------------------
-- Table structure for lf_hairdresser_apply
-- ----------------------------
DROP TABLE IF EXISTS `lf_hairdresser_apply`;
CREATE TABLE `lf_hairdresser_apply`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `work_year` int(0) NULL DEFAULT NULL COMMENT '工作年限',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '个人简介',
  `pic` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '作品，逗号分割',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1=待处理 2=已处理',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '申请时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '发型师申请' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_hairdresser_apply
-- ----------------------------
INSERT INTO `lf_hairdresser_apply` VALUES (3, 19, '哈哈', '13800000008', 3, '擅长女士剪发染发烫发', 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/2bc664dad794ad076a5dec581d226a0c.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/25a734a14eeef20432819ae310fbe7d0.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/d8d2c9a28e9319563eda31af03589899.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/33adaaf114894c63885ad6c6a17f45db.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/02d54f9b7c022f25f232f90b18d59492.png,https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/15/6e78daffa5fe34b386679b1f59ba5508.jpg', 2, '2025-09-15 16:56:36', '2026-02-26 14:11:42');
INSERT INTO `lf_hairdresser_apply` VALUES (4, 28, '何主理', '13800000002', 5, '擅长快剪和烫发，会销售，会卖卡。', 'https://lfd.xianmaxiong.com/upload/2026/02/25/225bc8fe-ab15-4db0-97f4-07a7f6b5ebf7.png,https://lfd.xianmaxiong.com/upload/2026/02/25/92ea001d-e3af-4ec4-abe3-faf7d3c4242e.png', 2, '2026-02-25 15:10:46', '2026-02-26 14:04:46');
INSERT INTO `lf_hairdresser_apply` VALUES (5, 27, '陈欢', '13800000001', 10, '我做理发师10年啦', 'https://lfd.xianmaxiong.com/upload/2026/02/26/bdc02a13-bb4a-429e-aedf-3cb3c24820e6.png,https://lfd.xianmaxiong.com/upload/2026/02/26/846a8d91-22b8-4f37-a12b-255f2551cd27.png,https://lfd.xianmaxiong.com/upload/2026/02/26/517a4b1c-966e-4e0c-9c46-0997e2eb368f.png,https://lfd.xianmaxiong.com/upload/2026/02/26/40f606cd-ca23-46bd-b2c2-cab83ea737ab.png,https://lfd.xianmaxiong.com/upload/2026/02/26/8f63a0a1-c3c0-4763-8beb-dfb245dc2ccb.png,https://lfd.xianmaxiong.com/upload/2026/02/26/37864b33-b618-4fbd-aaf0-c58dc270611f.png,https://lfd.xianmaxiong.com/upload/2026/02/26/0df0ff04-2c5f-48d2-ae0c-fb265a3696ed.png', 2, '2026-02-26 17:47:45', '2026-05-14 15:36:41');
INSERT INTO `lf_hairdresser_apply` VALUES (6, 31, '锵锵锵', '13800000004', 10, '爱美，爱理发。', 'https://lfd.xianmaxiong.com/upload/2026/03/02/cc6dbdbd-784b-467c-99d1-3be8dfc4d858.jpg,https://lfd.xianmaxiong.com/upload/2026/03/02/5d50b87e-ac4e-493f-9939-4a0a69ddfb44.jpg', 2, '2026-03-02 18:12:46', '2026-03-02 18:12:56');

-- ----------------------------
-- Table structure for lf_hairdresser_item
-- ----------------------------
DROP TABLE IF EXISTS `lf_hairdresser_item`;
CREATE TABLE `lf_hairdresser_item`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `item_id` bigint(0) NULL DEFAULT NULL COMMENT '服务项目id',
  `hairdresser_id` bigint(0) NULL DEFAULT NULL COMMENT '发型师id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 27 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '发型师服务项目' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_hairdresser_item
-- ----------------------------
INSERT INTO `lf_hairdresser_item` VALUES (2, 1, 1);
INSERT INTO `lf_hairdresser_item` VALUES (3, 2, 1);
INSERT INTO `lf_hairdresser_item` VALUES (8, 5, 6);
INSERT INTO `lf_hairdresser_item` VALUES (9, 4, 6);
INSERT INTO `lf_hairdresser_item` VALUES (10, 5, 7);
INSERT INTO `lf_hairdresser_item` VALUES (11, 4, 7);
INSERT INTO `lf_hairdresser_item` VALUES (12, 6, 8);
INSERT INTO `lf_hairdresser_item` VALUES (13, 5, 8);
INSERT INTO `lf_hairdresser_item` VALUES (14, 4, 8);
INSERT INTO `lf_hairdresser_item` VALUES (15, 8, 9);
INSERT INTO `lf_hairdresser_item` VALUES (16, 7, 9);
INSERT INTO `lf_hairdresser_item` VALUES (17, 6, 10);
INSERT INTO `lf_hairdresser_item` VALUES (24, 10, 12);
INSERT INTO `lf_hairdresser_item` VALUES (25, 9, 12);
INSERT INTO `lf_hairdresser_item` VALUES (26, 11, 12);

-- ----------------------------
-- Table structure for lf_production
-- ----------------------------
DROP TABLE IF EXISTS `lf_production`;
CREATE TABLE `lf_production`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  `hairdresser_id` bigint(0) NULL DEFAULT NULL COMMENT '发型师ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '作品标题',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '作品图片',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '作品' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_production
-- ----------------------------
INSERT INTO `lf_production` VALUES (1, 1, 1, '韩式光头', 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/09/492a115d8b98a64eaed793580a131b91.png', 1, '2025-07-09 13:46:32', '2025-09-09 14:15:23');
INSERT INTO `lf_production` VALUES (2, 1, 1, '韩式大光头', 'https://xianyu.xianmaxiong.com/file/uploadPath/2025/09/09/492a115d8b98a64eaed793580a131b91.png', 1, '2025-07-09 13:46:39', '2025-09-09 14:15:24');
INSERT INTO `lf_production` VALUES (3, 5, 6, '羊毛卷', 'https://lfd.xianmaxiong.com/upload/2026/01/28/60d0e17b-c27b-4772-a4a3-2cf8e716374d.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/5f1635de-d5c3-4277-bebb-483c8635306e.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/769934a2-6cdc-4d6f-8335-beb7569d6528.jpg', NULL, '2026-01-28 10:41:03', '2026-01-28 10:41:03');
INSERT INTO `lf_production` VALUES (4, 5, 6, '摩卡棕', 'https://lfd.xianmaxiong.com/upload/2026/01/28/f50592ba-95fc-4a7a-a453-705ab09563b4.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/03b9cc9b-0df4-427e-b725-72c3f7f64958.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/ccdb6966-a66a-470a-adc3-a3586fac5bea.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/162be14d-22ec-448a-b632-216056d71d16.jpg', NULL, '2026-01-28 10:41:03', '2026-01-28 10:41:03');
INSERT INTO `lf_production` VALUES (5, 5, 7, '羊毛卷', 'https://lfd.xianmaxiong.com/upload/2026/01/28/aa12670f-07dd-401a-a6e4-06a7ea843596.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/0184d354-b1b6-4d63-868b-e8911363ca83.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/e0c35a84-2bee-4f89-b217-7b67cf1bd797.jpg', NULL, '2026-01-28 13:22:17', '2026-01-28 13:22:17');
INSERT INTO `lf_production` VALUES (6, 5, 7, '摩卡棕', 'https://lfd.xianmaxiong.com/upload/2026/01/28/16de3c6f-ab4d-4461-8361-0f8fb0dc0664.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/2643a477-4d56-4e0a-8015-0ba86d2a74cf.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/957435cb-caac-49a6-a425-a7c3d2cea521.jpg,https://lfd.xianmaxiong.com/upload/2026/01/28/3f52cb29-5724-4dc0-b085-d82fa88f0775.jpg', NULL, '2026-01-28 13:22:17', '2026-01-28 13:22:17');
INSERT INTO `lf_production` VALUES (7, 5, 8, '高层次剪发', 'https://lfd.xianmaxiong.com/upload/2026/01/30/bf1f67cc-629c-48ad-8866-b54b2e91dcf6.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/108b8bd8-8c25-41e0-8018-e295f1a5af32.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/5cf219c0-017f-4e20-90e8-afc5320db243.jpg', NULL, '2026-01-30 15:04:13', '2026-01-30 15:04:12');
INSERT INTO `lf_production` VALUES (8, 5, 8, '羊毛卷', 'https://lfd.xianmaxiong.com/upload/2026/01/30/c86f2ba7-3c21-4401-bd46-78fba1b60dff.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/ba369562-f579-4f96-9b63-3ecf68e96f82.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/24bcb6a9-b3aa-4cc0-ad6f-d74ff492ee63.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/efdb6237-7d86-4fc1-9e64-bfb1932ca7f8.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/9ae665f8-685a-4a2c-878f-612206023b90.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/afd85cdb-af34-49bd-9fe5-e576b2d32547.jpg', NULL, '2026-01-30 15:04:13', '2026-01-30 15:04:12');
INSERT INTO `lf_production` VALUES (9, 5, 8, '摩卡棕', 'https://lfd.xianmaxiong.com/upload/2026/01/30/a615d7ee-4517-4cab-9ca8-907f1c507625.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/009dc2f2-6db6-4238-a049-ccfd85d3594b.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/f66af714-ecca-4c84-9659-6287be49bcb9.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/ff0a7f3b-59c7-4c75-8fc3-af064c2d034e.jpg', NULL, '2026-01-30 15:04:13', '2026-01-30 15:04:12');
INSERT INTO `lf_production` VALUES (11, 7, 9, '烫发一', 'https://lfd.xianmaxiong.com/upload/2026/02/25/05df59e7-af9c-4f32-95c5-bc9cd6d74736.png', NULL, '2026-02-25 15:17:02', '2026-02-25 07:17:01');
INSERT INTO `lf_production` VALUES (12, 5, 10, '1', NULL, NULL, '2026-02-26 13:14:08', '2026-02-26 05:14:08');
INSERT INTO `lf_production` VALUES (20, 7, 12, '烫发一', 'https://lfd.xianmaxiong.com/upload/2026/03/02/a9e45a32-95ab-4e3e-a6c3-f72ccc0b77e0.png', NULL, '2026-02-26 18:09:14', '2026-03-02 17:06:01');
INSERT INTO `lf_production` VALUES (21, 7, 12, '烫发二', 'https://lfd.xianmaxiong.com/upload/2026/03/02/31038850-cc1f-462d-8723-5e9c167dd72f.png,https://lfd.xianmaxiong.com/upload/2026/03/02/f84f3778-d93e-485f-8dcb-8011eb15cbf8.png', NULL, '2026-02-26 18:09:14', '2026-03-02 17:06:17');

-- ----------------------------
-- Table structure for lf_service_item
-- ----------------------------
DROP TABLE IF EXISTS `lf_service_item`;
CREATE TABLE `lf_service_item`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  `service_type_id` bigint(0) NULL DEFAULT NULL COMMENT '服务项目类型ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '服务项目名称',
  `item_duration` int(0) NULL DEFAULT NULL COMMENT '服务项目时长（分钟）',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '服务项目描述',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '原价',
  `vip_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1=上架 2=下架',
  `slide_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '轮播图',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '服务项目' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_service_item
-- ----------------------------
INSERT INTO `lf_service_item` VALUES (1, 1, 1, '男士理发', 10, '常规理发', '123.png', 100.00, 0.01, '2025-07-09 13:35:20', '2026-01-26 14:48:42', 1, NULL);
INSERT INTO `lf_service_item` VALUES (2, 1, 1, '女士理发', 60, '常规理发', '123.png', 200.00, 0.02, '2025-07-09 13:35:39', '2026-01-26 14:48:43', 2, NULL);
INSERT INTO `lf_service_item` VALUES (4, 5, 3, '时尚羊毛卷', 120, '时尚羊毛卷，可选杠粗细，有图可参考1', 'https://lfd.xianmaxiong.com/upload/2026/01/27/c33b9a92-ac04-400e-9329-f576d39e24d3.jpg', 258.00, 201.00, '2026-01-27 15:10:36', '2026-02-28 16:20:35', 1, 'https://lfd.xianmaxiong.com/upload/2026/01/27/38c8afee-4769-44e4-8ff5-d25ceec53b31.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/38d91969-4017-4e5d-9bb4-cba21d9781c0.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/e1742f1a-bca6-4eed-ab7c-4852ed6fa1ae.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/9f1df357-09db-4ede-9f75-8425b24f3dcc.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/af0ad6c2-b2da-40df-902a-6de2ba491970.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/8694f881-518f-4ac3-9eb5-a1d5fd6ef0aa.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/03345b02-4342-4bbd-a5b3-79465d08cc89.jpg');
INSERT INTO `lf_service_item` VALUES (5, 5, 2, '奶茶棕-染发', 60, '日常显白的雾感奶茶棕，不挑肤色，超级显白', 'https://lfd.xianmaxiong.com/upload/2026/01/27/b0e1201f-909d-47e3-b901-bd2a9f628940.jpg', 189.00, 128.00, '2026-01-27 17:23:59', '2026-01-28 14:41:21', 1, 'https://lfd.xianmaxiong.com/upload/2026/01/27/e50fe958-98d3-4b39-bb63-6792e0d3785d.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/2112fe61-d4f1-4b3d-afdc-7e29fac97b45.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/c6bbfda1-fd3f-4462-8c3b-374a3dc06ed3.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/37d142bf-aad9-4f78-845b-0c82852d7537.jpg');
INSERT INTO `lf_service_item` VALUES (6, 5, 1, '高层次锁骨发-剪发', 30, '不挑脸型，看起来温柔又气质', 'https://lfd.xianmaxiong.com/upload/2026/01/27/ccbbfe7b-16de-46f7-ac51-7d2b5a87ab19.jpg', 45.00, 30.00, '2026-01-27 17:27:42', '2026-03-02 18:07:27', 1, 'https://lfd.xianmaxiong.com/upload/2026/01/27/f04f52fc-628e-47c0-93e3-e1449f7c2c06.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/f3ca3363-b26c-43f4-bbbf-a8457a737ff8.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/ff3717cb-0601-45f2-97ca-2fdb59a1d163.jpg,https://lfd.xianmaxiong.com/upload/2026/01/27/c289f4ec-bb20-4987-ac29-8ba00db9c384.jpg');
INSERT INTO `lf_service_item` VALUES (9, 7, 1, '洗头', 10, '洗头', 'https://lfd.xianmaxiong.com/upload/2026/03/02/b08fa295-e502-4b72-a23c-3ff65f314aee.png', 0.01, 18.00, '2026-02-26 14:31:53', '2026-03-02 18:35:29', 1, '');
INSERT INTO `lf_service_item` VALUES (10, 7, 1, '超值洗剪吹', 45, '超值洗剪吹，你值得拥有。', 'https://lfd.xianmaxiong.com/upload/2026/03/02/c3d969d4-e635-4e95-94e1-53e46f63cf90.png', 25.00, 20.00, '2026-02-26 16:26:07', '2026-03-02 18:20:00', 1, 'https://lfd.xianmaxiong.com/upload/2026/03/02/7850a9b6-dcfa-4d0a-98d4-05183261f4e7.png');
INSERT INTO `lf_service_item` VALUES (11, 7, 3, '离子烫', 120, '离子烫，最流行，快来找我。', 'https://lfd.xianmaxiong.com/upload/2026/03/03/f3d15b26-58e5-40aa-a14f-0d869e85c0a0.jpg', 120.00, 100.00, '2026-03-03 14:36:17', '2026-03-03 14:36:17', 1, 'https://lfd.xianmaxiong.com/upload/2026/03/03/b604daa6-3e8f-410c-9849-d153c037e2ba.jpg,https://lfd.xianmaxiong.com/upload/2026/03/03/ec403fc8-f487-45fe-82d1-85d01f410095.jpg,https://lfd.xianmaxiong.com/upload/2026/03/03/20ab05a2-d718-49d6-bc73-d7d9336850ac.jpg');

-- ----------------------------
-- Table structure for lf_service_type
-- ----------------------------
DROP TABLE IF EXISTS `lf_service_type`;
CREATE TABLE `lf_service_type`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '服务类型名称',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '服务项目类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_service_type
-- ----------------------------
INSERT INTO `lf_service_type` VALUES (1, '理发', '2025-07-09 13:34:10', '2025-07-09 13:34:09');
INSERT INTO `lf_service_type` VALUES (2, '染发', '2025-07-09 13:34:14', '2025-07-09 13:34:14');
INSERT INTO `lf_service_type` VALUES (3, '烫发', '2025-07-09 13:34:22', '2025-07-09 13:34:22');

-- ----------------------------
-- Table structure for lf_shop_info
-- ----------------------------
DROP TABLE IF EXISTS `lf_shop_info`;
CREATE TABLE `lf_shop_info`  (
  `shop_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺名称',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺图片',
  `business_hours` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业时间',
  `status` int(0) NULL DEFAULT NULL COMMENT '是否营业中 0:未营业 1:营业中 2:待审核 3:审核拒绝',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '审核理由',
  `contact` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '联系电话',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '店铺介绍',
  `lat` decimal(10, 6) NULL DEFAULT NULL COMMENT '纬度',
  `lng` decimal(10, 6) NULL DEFAULT NULL COMMENT '经度',
  `province` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省',
  `city` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '市',
  `district` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '区',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '详细地址',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `location` point GENERATED ALWAYS AS (point(`lng`,`lat`)) STORED COMMENT '地理位置点（用于空间索引）' NOT NULL,
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '店铺金额',
  `slider_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '轮播图',
  PRIMARY KEY (`shop_id`) USING BTREE,
  SPATIAL INDEX `idx_location`(`location`)
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '店铺信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_shop_info
-- ----------------------------
INSERT INTO `lf_shop_info` VALUES (5, 20, '椰岛-理发店', 'https://lfd.xianmaxiong.com/upload/2026/01/27/a6133578-305f-458e-8ec2-cb1f54978081.jpg', '10:00-22:00', 1, '1', '13800000003', '会员充值满100减50，剪发可用6次', 34.238008, 108.897600, '陕西省', '西安市', '雁塔区', '丹枫国际', '2026-01-27 11:25:33', '2026-03-03 18:24:42', DEFAULT, 845.00, 'https://lfd.xianmaxiong.com/upload/2026/01/30/46e39b86-71a8-4ea7-a9cc-9ff2795b9cf0.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/459aeb1b-577c-4dc0-b92b-4a6a4f171517.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/48e39c73-a95b-4993-80d8-53a60c96c612.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/847b4302-1d22-47fb-8816-1c919dca28ee.jpg');
INSERT INTO `lf_shop_info` VALUES (7, 26, '美尚理发', 'https://lfd.xianmaxiong.com/upload/2026/01/27/a6133578-305f-458e-8ec2-cb1f54978081.jpg', '10:00-22:00', 0, '', '13800000005', '美尚理发，您的美时尚专家。', 34.238703, 108.898002, '陕西省', '西安市', '雁塔区', '朗臣大厦', '2026-02-25 13:39:37', '2026-03-03 16:51:46', DEFAULT, 20.01, 'https://lfd.xianmaxiong.com/upload/2026/01/30/46e39b86-71a8-4ea7-a9cc-9ff2795b9cf0.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/459aeb1b-577c-4dc0-b92b-4a6a4f171517.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/48e39c73-a95b-4993-80d8-53a60c96c612.jpg,https://lfd.xianmaxiong.com/upload/2026/01/30/847b4302-1d22-47fb-8816-1c919dca28ee.jpg');
INSERT INTO `lf_shop_info` VALUES (8, 27, '深夜理发店', 'https://lfd.xianmaxiong.com/upload/2026/02/28/789f2000-9a24-4332-9656-df6dcadb664d.png', '00:00-04:00', 2, 'dfdsfsdf', '13800000001', '深夜理发店，理出灵活。', 34.222045, 108.948570, '陕西省', '西安市', '雁塔区', '西安市雁塔区人民政府', '2026-02-28 09:17:25', '2026-03-03 14:51:57', DEFAULT, 0.00, 'https://lfd.xianmaxiong.com/upload/2026/02/28/0c937b60-a42f-498c-8386-2bcad5321080.png,https://lfd.xianmaxiong.com/upload/2026/02/28/0ca83a96-b038-4bc3-b174-b146e8df0e28.png');
INSERT INTO `lf_shop_info` VALUES (10, 31, '徐州理发', 'https://lfd.xianmaxiong.com/upload/2026/03/02/a142c131-c995-4e50-9709-4406fc975c23.jpg', '09:00-18:00', 2, 'sdsdsd', '1832968810', '来这里，让你变美。', 34.239220, 108.898690, '陕西省', '西安市', '雁塔区', '蓝溪国际酒店', '2026-03-02 17:15:39', '2026-03-02 18:12:06', DEFAULT, 0.00, 'https://lfd.xianmaxiong.com/upload/2026/03/02/d50cbdce-eda9-41a5-b020-9eb3ccb3b06b.jpg,https://lfd.xianmaxiong.com/upload/2026/03/02/080e5363-157f-418d-8f13-2373620d4b10.jpg');

-- ----------------------------
-- Table structure for lf_time_period
-- ----------------------------
DROP TABLE IF EXISTS `lf_time_period`;
CREATE TABLE `lf_time_period`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `start_time` time(0) NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` time(0) NULL DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 25 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '预约时间段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_time_period
-- ----------------------------
INSERT INTO `lf_time_period` VALUES (1, '09:00:00', '09:30:00');
INSERT INTO `lf_time_period` VALUES (2, '09:30:00', '10:00:00');
INSERT INTO `lf_time_period` VALUES (3, '10:00:00', '10:30:00');
INSERT INTO `lf_time_period` VALUES (4, '10:30:00', '11:00:00');
INSERT INTO `lf_time_period` VALUES (5, '11:00:00', '11:30:00');
INSERT INTO `lf_time_period` VALUES (6, '11:30:00', '12:00:00');
INSERT INTO `lf_time_period` VALUES (7, '12:00:00', '12:30:00');
INSERT INTO `lf_time_period` VALUES (8, '12:30:00', '13:00:00');
INSERT INTO `lf_time_period` VALUES (9, '13:00:00', '13:30:00');
INSERT INTO `lf_time_period` VALUES (10, '13:30:00', '14:00:00');
INSERT INTO `lf_time_period` VALUES (11, '14:00:00', '14:30:00');
INSERT INTO `lf_time_period` VALUES (12, '14:30:00', '15:00:00');
INSERT INTO `lf_time_period` VALUES (13, '15:00:00', '15:30:00');
INSERT INTO `lf_time_period` VALUES (14, '15:30:00', '16:00:00');
INSERT INTO `lf_time_period` VALUES (15, '16:00:00', '16:30:00');
INSERT INTO `lf_time_period` VALUES (16, '16:30:00', '17:00:00');
INSERT INTO `lf_time_period` VALUES (17, '17:00:00', '17:30:00');
INSERT INTO `lf_time_period` VALUES (18, '17:30:00', '18:00:00');
INSERT INTO `lf_time_period` VALUES (19, '18:00:00', '18:30:00');
INSERT INTO `lf_time_period` VALUES (20, '18:30:00', '19:00:00');
INSERT INTO `lf_time_period` VALUES (21, '19:00:00', '19:30:00');
INSERT INTO `lf_time_period` VALUES (22, '19:30:00', '20:00:00');
INSERT INTO `lf_time_period` VALUES (23, '20:00:00', '20:30:00');
INSERT INTO `lf_time_period` VALUES (24, '20:30:00', '21:00:00');

-- ----------------------------
-- Table structure for lf_user_card
-- ----------------------------
DROP TABLE IF EXISTS `lf_user_card`;
CREATE TABLE `lf_user_card`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `giver_user_id` bigint(0) NULL DEFAULT NULL COMMENT '赠送者用户id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'u礼卡名称',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT 'u礼卡封面',
  `face_value` decimal(10, 2) NULL DEFAULT NULL COMMENT '面值',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '价格',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态: 1: 待绑定 2:已绑定 3:待领取 4:已领取',
  `give_time` datetime(0) NULL DEFAULT NULL COMMENT '赠送时间',
  `balance` decimal(10, 2) NULL DEFAULT NULL COMMENT '余额',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户u礼卡' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of lf_user_card
-- ----------------------------
INSERT INTO `lf_user_card` VALUES (18, 27, NULL, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, NULL, 10.00, '2026-02-28 16:02:58', '2026-02-28 16:03:04');
INSERT INTO `lf_user_card` VALUES (19, 21, NULL, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, NULL, 0.00, '2026-02-28 16:15:00', '2026-02-28 16:15:03');
INSERT INTO `lf_user_card` VALUES (20, 26, 27, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, '2026-02-28 16:16:15', 150.00, '2026-02-28 16:15:47', '2026-02-28 16:16:15');
INSERT INTO `lf_user_card` VALUES (21, 21, NULL, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, NULL, 150.00, '2026-02-28 17:25:21', '2026-02-28 17:25:24');
INSERT INTO `lf_user_card` VALUES (22, 31, NULL, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, NULL, 135.00, '2026-03-02 17:11:59', '2026-03-02 17:12:18');
INSERT INTO `lf_user_card` VALUES (23, 26, NULL, '优剪一下 C位出道', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/18b999175eb850bab42426c92d256f1a.png', 150.00, 100.00, 2, NULL, 150.00, '2026-03-03 14:41:02', '2026-03-03 14:41:07');

-- ----------------------------
-- Table structure for message_info
-- ----------------------------
DROP TABLE IF EXISTS `message_info`;
CREATE TABLE `message_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '消息id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '内容',
  `image` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片 逗号分隔',
  `is_see` tinyint(1) NULL DEFAULT NULL COMMENT '是否查看 1已查看 2未查看',
  `url` mediumtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '地址',
  `type` tinyint(0) NULL DEFAULT NULL COMMENT '类型 1系统公告 2用户消息',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `data_id` bigint(0) NULL DEFAULT NULL COMMENT '服务id',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 50 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message_info
-- ----------------------------
INSERT INTO `message_info` VALUES (49, '系统通知', '您的司机入驻审核未通过, 原因: 拒绝原因', NULL, 2, NULL, 2, 16, 1, '2024-09-26 15:27:08', NULL);

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '订单编号',
  `appointment_id` bigint(0) NULL DEFAULT NULL COMMENT '预约id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `coupon_id` bigint(0) NULL DEFAULT NULL COMMENT '优惠券id',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '实际支付金额',
  `status` int(0) NULL DEFAULT NULL COMMENT '订单状态 0:未支付 1:已支付 2:已完成 3:已取消 4: 退款中 5: 已退款',
  `type` int(0) NOT NULL COMMENT '订单类型 1:预约订单',
  `payable_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '应付金额',
  `coupon_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券抵扣金额',
  `card_id` bigint(0) NULL DEFAULT NULL COMMENT 'u礼卡ID',
  `card_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT 'u礼卡抵扣金额',
  `platform` int(0) NULL DEFAULT NULL COMMENT '支付平台 1微信 2支付宝 3paypal 4stripe 5余额',
  `verify_time` datetime(0) NULL DEFAULT NULL COMMENT '核销时间',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `appointment_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '预约姓名',
  `appointment_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '预约手机号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 121 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '订单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------

-- ----------------------------
-- Table structure for pay_details
-- ----------------------------
DROP TABLE IF EXISTS `pay_details`;
CREATE TABLE `pay_details`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '充值id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `platform` int(0) NULL DEFAULT NULL COMMENT '支付平台 1微信 2支付宝 3paypal 4stripe 5余额',
  `trade_type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付类型 应用：APP 网页：WEB 小程序：JSAPI',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '订单编号',
  `trade_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '第三方平台支付流水号',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `business_type` tinyint(0) NULL DEFAULT NULL COMMENT '业务类型 业务类型 1：预约服务 2：开通vip 3: 购买u礼卡 9: 退款',
  `state` tinyint(0) NULL DEFAULT NULL COMMENT '0待支付 1支付成功 2失败',
  `pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `extend` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '扩展字段',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 407 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户支付详情' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pay_details
-- ----------------------------

-- ----------------------------
-- Table structure for shop_wallet_transaction
-- ----------------------------
DROP TABLE IF EXISTS `shop_wallet_transaction`;
CREATE TABLE `shop_wallet_transaction`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '内容',
  `direction` tinyint(0) NULL DEFAULT NULL COMMENT '资金流向: 1=收入, 2=支出',
  `transaction_type` int(0) NULL DEFAULT NULL COMMENT '交易类型: 1=充值, 2=消费, 3=退款, 4=提现, 5=系统调整',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '店铺金额交易详情' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of shop_wallet_transaction
-- ----------------------------
INSERT INTO `shop_wallet_transaction` VALUES (1, 5, 189.00, '收益到账', '收益到账: 189.00', 1, NULL, '2026-01-30 15:22:54', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (2, 5, 258.00, '收益到账', '收益到账: 258.00', 1, NULL, '2026-01-30 17:04:53', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (3, 5, 258.00, '收益到账', '收益到账: 258.00', 1, NULL, '2026-01-30 17:08:19', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (4, 5, 258.00, '收益到账', '收益到账: 258.00', 1, NULL, '2026-01-30 17:09:28', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (5, 5, 10.00, '提现', '提现: 10', 2, NULL, '2026-01-30 17:15:56', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (6, 5, 15.00, '提现', '提现: 15', 2, NULL, '2026-01-30 17:16:55', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (8, 7, 0.01, '收益到账', '收益到账: 0.01', 1, NULL, '2026-02-26 15:34:20', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (9, 5, 189.00, '收益到账', '收益到账: 189.00', 1, NULL, '2026-02-26 16:20:18', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (10, 5, 189.00, '收益到账', '收益到账: 189.00', 1, NULL, '2026-02-26 16:20:20', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (11, 5, 189.00, '收益到账', '收益到账: 189.00', 1, NULL, '2026-02-26 16:20:21', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (12, 7, 25.00, '收益到账', '收益到账: 25.00', 1, NULL, '2026-02-28 09:37:08', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (13, 7, 0.00, '收益到账', '收益到账: 0.00', 1, NULL, '2026-02-28 11:06:11', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (14, 7, 10.00, '提现', '提现: 10', 2, NULL, '2026-02-28 17:38:41', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (15, 7, 20.00, '提现', '提现: 20', 2, NULL, '2026-02-28 17:39:36', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (16, 7, 0.00, '收益到账', '收益到账: 0.00', 1, NULL, '2026-03-03 15:00:21', NULL);
INSERT INTO `shop_wallet_transaction` VALUES (17, 5, 45.00, '收益到账', '收益到账: 45.00', 1, NULL, '2026-03-03 18:24:42', NULL);

-- ----------------------------
-- Table structure for sms_template
-- ----------------------------
DROP TABLE IF EXISTS `sms_template`;
CREATE TABLE `sms_template`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `biz_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '业务标识 例如: login register',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '模板内容',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '短信模板' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sms_template
-- ----------------------------
INSERT INTO `sms_template` VALUES (1, 'login', '【%s】验证码：%s,此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息。', '2025-07-09 13:12:39', '2025-09-15 15:17:06');
INSERT INTO `sms_template` VALUES (2, 'register', '【%s】验证码：%s,此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息。', '2025-07-09 13:13:21', '2025-09-15 15:17:03');
INSERT INTO `sms_template` VALUES (3, 'common', '【%s】您的验证码是%s。如非本人操作，请忽略本短信', '2025-07-09 13:14:02', '2025-09-15 15:16:59');

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '验证码',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'value',
  `status` tinyint(0) NULL DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `param_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型',
  `param_type_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型描述',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 94 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'file_storage_type', '', 1, '上传文件存储平台 local:本地 s3:s3云存储 ali: 阿里OSS', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (2, 'file_local_upload_path', '', 1, '本地上传路径', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (3, 'sms_provider', '', 1, '短信平台 1:腾讯云 2: 阿里云 3: 短信宝', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (4, 'sms_smsbao_username', '', 1, '短信宝用户名', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (5, 'sms_smsbao_password', '', 1, '短信宝密码', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (6, 'sms_ali_access_key', '', 1, '阿里云短信accessKeyId', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (7, 'sms_ali_access_secret', '', 1, '阿里云短信accessSecret', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (8, 'sys_server_name', '', 1, '后台服务名称', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (9, 'sms_tencent_client_id', '', 1, '腾讯云短信clientId', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (10, 'sms_tencent_client_secret', '', 1, '腾讯云短信clientSecret', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (11, 'sys_h5_domain', '', 1, 'h5服务域名配置', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (12, 'sys_admin_domain', '', 1, '后台管理平台域名配置', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (18, 'pay_ali_appid', '', 1, '支付宝appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (19, 'pay_ali_public_key', '', 1, '支付宝公钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (20, 'pay_ali_private_key', '', 1, '支付宝商户秘钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (28, 'sys_wechat_app_appid', '', 1, '微信APPappId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (29, 'pay_wechat_mch_key', '', 1, '微信商户key', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (30, 'pay_wechat_mch_id', '', 1, '微信商户号mchId', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (31, 'sys_wechat_h5_appid', '', 1, '微信公众号appId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (32, 'sys_wechat_jsapi_appid', '', 1, '微信小程序appId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (33, 'mail_host', '', 1, '邮箱服务器地址', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (34, 'mail_send_mail', '', 1, '发送信息邮箱', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (35, 'mail_port', '', 1, '邮箱端口号', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (36, 'mail_auth_code', '', 1, '邮箱授权码', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (39, 'file_bt_endpoint', '', 1, '宝塔上传地址', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (41, 'sys_domain', '', 1, '域名', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (43, 'pay_wx_mch_key', '', 1, '微信支付商户秘钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (44, 'pay_wx_mch_id', '', 1, '微信支付商户号', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (45, 'pay_wx_app_id', '', 1, '微信支付app appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (46, 'pay_wx_h5_app_id', '', 1, '微信支付h5 appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (47, 'pay_wx_jsapi_app_id', '', 1, '微信支付jsapi appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (50, 'file_endpoint', '', 1, '第三方文件存储endpoint', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (51, 'file_bucket', '', 1, '第三方文件存储bucket', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (52, 'file_ali_oss_accessKeyId', '', 1, '阿里oss accessKeyId', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (53, 'file_ali_oss_secretAccessKey', '', 1, '阿里oss secretAccessKey', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (54, 'pay_ali_app_cert_path', '', 1, '支付宝应用公钥证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (59, 'pay_ali_alipay_public_cert_path', '', 1, '支付宝公钥证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (60, 'pay_ali_root_cert_path', '', 1, '支付宝根证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (61, 'pay_ali_mode', '', 1, '支付宝支付模式 1: 普通公钥模式 2: 证书模式', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (62, 'pay_ali_sandbox', '', 1, '支付宝是否开启沙箱模式 1: 是 2: 否', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (65, 'service_fee_rate', '', 1, '手续费', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (66, 'biz_prepay_text', '', 1, 'U礼卡预付章程', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (67, 'biz_use_rule', '', 1, 'U礼卡购买与使用规则', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (71, 'biz_withdraw_max_amount', '', 1, '最大提现金额', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (72, 'biz_withdraw_min_amount', '', 1, '最小提现金额', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (73, 'biz_withdraw_rate', '', 1, '提现手续费', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (74, 'biz_user_service_contract', '', 1, '用户服务协议', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (75, 'biz_user_privacy', '', 1, '隐私政策', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (76, 'biz_customer_type', '', 1, '客服类型', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (77, 'biz_customer_phone', '', 1, '客服电话', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (79, 'biz_customer_qrcode', '', 1, '客服二维码', 'pic', '图片配置');
INSERT INTO `sys_config` VALUES (80, 'biz_customer_wx', '', 1, '客服微信号', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (81, 'biz_customer_link', '', 1, '企业微信客服链接', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (82, 'biz_customer_appid', '', 1, '企业微信客服appid', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (83, 'biz_about_us', '', 1, '关于我们', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (84, 'biz_out_contract', '', 1, '用户注销协议', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (85, 'wx_js_appid', '', 1, '微信小程序appid', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (86, 'wx_js_secret', '', 1, '微信小程序secret', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (87, 'biz_invite_code', '', 1, '默认邀请码', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (89, 'map_platform', '', 1, '地图平台 tencent: 腾讯地图 tianditu：天地图 google：谷歌地图 amap: 高德地图', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (90, 'map_tianditu_key', '', 1, '天地图key', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (91, 'sys_invite_poster', '', 1, '邀请海报 ', 'pic', '图片配置');
INSERT INTO `sys_config` VALUES (92, 'sys_invite_text', '', 1, '邀请语', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (93, 'sys_app_download', '', 1, 'app下载链接', 'sys', '系统配置');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典类型',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典码',
  `value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典值',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `del_flag` int(0) NULL DEFAULT 0 COMMENT '删除标记  -1：已删除  0：正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `type`(`type`, `code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '数据字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '请求参数',
  `time` bigint(0) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 111 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(0) NULL DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(0) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 359 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '菜单管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, 0, '系统管理', NULL, NULL, 0, 'Tools', 20);
INSERT INTO `sys_menu` VALUES (2, 1, '管理员列表', 'user', NULL, 1, 'User', 1);
INSERT INTO `sys_menu` VALUES (3, 1, '角色管理', 'role', NULL, 1, 'UserFilled', 2);
INSERT INTO `sys_menu` VALUES (4, 1, '菜单管理', 'menu', NULL, 1, 'Memo', 3);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (32, 0, '用户中心', 'userList', NULL, 1, 'UserFilled', 2);
INSERT INTO `sys_menu` VALUES (34, 0, '财务中心', 'financeList', '', 1, 'Stamp', 2);
INSERT INTO `sys_menu` VALUES (35, 0, '消息中心', 'message', '', 1, 'ChatLineRound', 3);
INSERT INTO `sys_menu` VALUES (38, 0, '首页装修', 'bannerList', '', 1, 'Aim', 4);
INSERT INTO `sys_menu` VALUES (39, 0, '系统配置', 'allocationList', '', 1, 'Setting', 19);
INSERT INTO `sys_menu` VALUES (40, 0, '数据中心', 'home', '', 1, 'Grid', 1);
INSERT INTO `sys_menu` VALUES (46, 32, '查看', '', 'userList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (47, 32, '删除', '', 'userList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (48, 34, '查看', '', 'financeList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (49, 34, '转账', '', 'financeList:transfer', 2, '', 0);
INSERT INTO `sys_menu` VALUES (50, 34, '退款', '', 'financeList:refund', 2, '', 0);
INSERT INTO `sys_menu` VALUES (78, 38, '查看', '', 'bannerList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (79, 38, '添加', '', 'bannerList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (80, 38, '修改', '', 'bannerList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (81, 38, '删除', '', 'bannerList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (82, 39, '查看', '', 'allocationList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (83, 39, '修改', '', 'sys:config:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (124, 35, '查看', 'message', 'message:list', 2, 'pinglun', 3);
INSERT INTO `sys_menu` VALUES (145, 0, '订单中心', 'orderCenter', '', 1, 'Document', 3);
INSERT INTO `sys_menu` VALUES (146, 145, '查看', '', 'orderCenter:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (148, 145, '修改', '', 'orderCenter:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (161, 0, '服务管理', '', '', 0, 'Box', 3);
INSERT INTO `sys_menu` VALUES (162, 161, '服务列表', 'courseManagement', '', 1, 'SetUp', 1);
INSERT INTO `sys_menu` VALUES (163, 162, '查看', '', 'shopAdmin:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (164, 162, '添加', '', 'shopAdmin:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (165, 162, '修改', '', 'shopAdmin:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (166, 162, '删除', '', 'shopAdmin:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (167, 161, '服务类型', 'courseType', '', 1, 'Reading', 1);
INSERT INTO `sys_menu` VALUES (168, 167, '查看', '', 'classifyAdmin:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (169, 167, '添加', '', 'classifyAdmin:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (170, 167, '修改', '', 'classifyAdmin:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (171, 167, '删除', '', 'classifyAdmin:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (172, 161, '商品规格', 'specification', '', 1, 'fenleilist', 0);
INSERT INTO `sys_menu` VALUES (173, 172, '查看', '', 'specification:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (174, 172, '添加', '', 'specification:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (175, 172, '修改', '', 'specification:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (176, 172, '删除', '', 'specification:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (177, 0, '商户管理', 'merchant', '', 1, 'HomeFilled', 3);
INSERT INTO `sys_menu` VALUES (178, 177, '查看', '', 'merchant:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (179, 177, '添加', '', 'merchant:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (180, 177, '修改', '', 'merchant:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (181, 177, '删除', '', 'merchant:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (182, 255, '会员配置', 'coupon', '', 1, 'ChromeFilled', 1);
INSERT INTO `sys_menu` VALUES (183, 182, '查看', '', 'coupon:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (184, 182, '添加', '', 'coupon:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (185, 182, '修改', '', 'coupon:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (186, 182, '删除', '', 'coupon:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (187, 255, '优惠券管理', 'couponYhq', '4', 1, 'Money', 4);
INSERT INTO `sys_menu` VALUES (188, 187, '查看', '', 'couponYhq:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (189, 187, '添加', '', 'couponYhq:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (190, 187, '修改', '', 'couponYhq:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (191, 187, '删除', '', 'couponYhq:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (202, 32, '修改金额', '', 'userList:updateMoney', 2, '', 0);
INSERT INTO `sys_menu` VALUES (203, 32, '修改状态', '', 'userList:updateStatus', 2, '', 0);
INSERT INTO `sys_menu` VALUES (205, 177, '退款', '', 'merchant:tuikuan', 2, '', 0);
INSERT INTO `sys_menu` VALUES (207, 145, '取餐', '', 'orderCenter:qucan', 2, '', 0);
INSERT INTO `sys_menu` VALUES (208, 0, '注销信息', 'messageZx', '', 1, 'ChatDotRound', 2);
INSERT INTO `sys_menu` VALUES (209, 208, '查看', '', 'messageZx:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (210, 208, '通过', '', 'messageZx:pass', 2, '', 0);
INSERT INTO `sys_menu` VALUES (211, 208, '拒绝', '', 'messageZx:refuse', 2, '', 0);
INSERT INTO `sys_menu` VALUES (212, 0, '跑腿模块', '', '', 0, 'fenleilist', 6);
INSERT INTO `sys_menu` VALUES (213, 212, '跑腿任务', 'missionRun', '', 1, 'log', 0);
INSERT INTO `sys_menu` VALUES (214, 213, '查看', '', 'missionRun:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (216, 213, '修改', '', 'missionRun:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (218, 212, '跑腿订单', 'orderCenterRun', '', 1, 'shuju', 0);
INSERT INTO `sys_menu` VALUES (219, 218, '查看', '', 'orderCenterRun:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (220, 212, '跑腿财务中心', 'financeListRun', '', 1, 'caiwu', 0);
INSERT INTO `sys_menu` VALUES (221, 220, '查看', '', 'financeListRun:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (222, 212, '申诉中心', 'business', '', 1, 'renwu1', 0);
INSERT INTO `sys_menu` VALUES (223, 222, '查看', '', 'business:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (224, 222, '通过', '', 'business:tongguo', 2, '', 0);
INSERT INTO `sys_menu` VALUES (225, 222, '拒绝', '', 'business:jujue', 2, '', 0);
INSERT INTO `sys_menu` VALUES (226, 212, '实名验证', 'autonym', '', 1, 'renwu1', 0);
INSERT INTO `sys_menu` VALUES (227, 226, '查看', '', 'autonym:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (228, 226, '审核通过', '', 'autonym:tongguo', 2, '', 0);
INSERT INTO `sys_menu` VALUES (229, 226, '审核拒绝', '', 'autonym:jujue', 2, '', 0);
INSERT INTO `sys_menu` VALUES (230, 222, '添加', '', 'business:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (231, 222, '修改', '', 'business:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (232, 222, '删除', '', 'business:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (235, 212, '跑腿骑手调度', 'riderScheduling', '', 1, 'shousuo', 5);
INSERT INTO `sys_menu` VALUES (236, 212, '同城服务类型', 'serviceType', '', 1, 'fenleilist', 0);
INSERT INTO `sys_menu` VALUES (237, 236, '查看', '', 'serviceType:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (238, 236, '添加', '', 'serviceType:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (239, 236, '修改', '', 'serviceType:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (240, 236, '删除', '', 'serviceType:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (241, 212, '骑手排行', 'riderTop', '', 1, 'tubiao', 0);
INSERT INTO `sys_menu` VALUES (242, 241, '查看', '', 'riderTop:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (244, 212, '跑腿消息中心', 'messageRun', '', 1, 'pinglun', 0);
INSERT INTO `sys_menu` VALUES (245, 244, '查看', '', 'messageRun:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (246, 212, '跑腿反馈中心', 'feedback', '', 1, 'renwu1', 0);
INSERT INTO `sys_menu` VALUES (247, 246, '查看', '', 'feedback:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (248, 300, '在线客服', 'vueMchat', '', 1, 'yonghul', 0);
INSERT INTO `sys_menu` VALUES (251, 220, '转账', '', 'financeListRun:transfer', 2, '', 0);
INSERT INTO `sys_menu` VALUES (252, 220, '拒绝', '', 'financeListRun:refund', 2, '', 0);
INSERT INTO `sys_menu` VALUES (253, 255, '优惠券领取记录', 'couponuser', '', 1, 'Collection', 4);
INSERT INTO `sys_menu` VALUES (254, 253, '查看', '', 'couponuser:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (255, 0, '营销管理', '', '', 0, 'Lollipop', 5);
INSERT INTO `sys_menu` VALUES (261, 1, '升级配置', 'app', '', 1, 'config', 0);
INSERT INTO `sys_menu` VALUES (262, 261, '查看', '', 'app:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (263, 261, '添加', '', 'app:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (264, 261, '修改', '', 'app:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (265, 261, '删除', '', 'app:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (271, 255, '会员特权', 'vipPrivilege', '', 1, 'CircleCheckFilled', 2);
INSERT INTO `sys_menu` VALUES (272, 271, '查看', '', 'vipPrivilege:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (273, 271, '添加', '', 'vipPrivilege:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (274, 271, '修改', '', 'vipPrivilege:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (275, 271, '删除', '', 'vipPrivilege:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (276, 32, '设置会员', '', 'userList:updateVip', 2, '', 0);
INSERT INTO `sys_menu` VALUES (277, 145, '退款', '', 'orderCenter:tuikuan', 2, '', 0);
INSERT INTO `sys_menu` VALUES (278, 212, '跑腿首页装修', 'bannerListRun', '', 1, 'config', 0);
INSERT INTO `sys_menu` VALUES (279, 278, '查看', '', 'bannerListRun:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (280, 278, '添加', '', 'bannerListRun:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (281, 278, '修改', '', 'bannerListRun:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (282, 278, '删除', '', 'bannerListRun:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (283, 161, '团购商品分类', 'groupBuyingType', '', 1, 'renwu', 1);
INSERT INTO `sys_menu` VALUES (284, 283, '查看', '', 'groupBuyingType:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (285, 283, '添加', '', 'groupBuyingType:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (286, 283, '修改', '', 'groupBuyingType:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (287, 283, '删除', '', 'groupBuyingType:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (288, 161, '团购商品中心', 'groupBuying', '', 1, 'fenleilist', 1);
INSERT INTO `sys_menu` VALUES (289, 288, '查看', '', 'groupBuying:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (290, 288, '添加', '', 'groupBuying:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (291, 288, '修改', '', 'groupBuying:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (292, 288, '删除', '', 'groupBuying:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (293, 0, '广告管理', 'advertisement', '', 1, 'ordercenter', 2);
INSERT INTO `sys_menu` VALUES (294, 212, '第三方订单', 'thirdPartyOrder', '', 1, 'renwu', 0);
INSERT INTO `sys_menu` VALUES (295, 255, '活动管理', 'integral', '', 1, 'leibie', 0);
INSERT INTO `sys_menu` VALUES (296, 295, '查看', '', 'integral:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (297, 295, '添加', '', 'integral:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (298, 295, '修改', '', 'integral:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (299, 295, '删除', '', 'integral:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (300, 0, '安全中心', '', '', 0, 'DataAnalysis', 7);
INSERT INTO `sys_menu` VALUES (301, 300, '聊天记录', 'chatRecord', '', 1, 'xiaoxi', 1);
INSERT INTO `sys_menu` VALUES (302, 301, '查看', '', 'chatRecord:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (303, 301, '删除', '', 'chatRecord:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (304, 300, '评价中心', 'commentList', '', 1, 'ChatLineSquare', 2);
INSERT INTO `sys_menu` VALUES (305, 304, '查看', '', 'comment:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (306, 304, '删除', '', 'comment:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (307, 300, '帮助中心', 'materialsList', '', 1, 'BellFilled', 3);
INSERT INTO `sys_menu` VALUES (308, 307, '查看', '', 'materialsList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (309, 307, '添加', '', 'materialsList:add', 2, '', 0);
INSERT INTO `sys_menu` VALUES (310, 307, '修改', '', 'materialsList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (311, 307, '删除', '', 'materialsList:delete', 2, '', 0);
INSERT INTO `sys_menu` VALUES (312, 0, '充值管理', NULL, NULL, 0, 'editor', 12);
INSERT INTO `sys_menu` VALUES (313, 255, 'U礼卡管理', 'couponCard', NULL, 1, 'Picture', 3);
INSERT INTO `sys_menu` VALUES (319, 312, '充值分类', 'IntegralGoods', NULL, 1, 'order', 0);
INSERT INTO `sys_menu` VALUES (320, 319, '查看', NULL, 'IntegralGoods:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (321, 319, '添加', NULL, 'IntegralGoods:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (322, 319, '修改', NULL, 'IntegralGoods:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (323, 319, '删除', NULL, 'IntegralGoods:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (324, 312, '充值记录', 'exchangeList', NULL, 1, 'renwu', 0);
INSERT INTO `sys_menu` VALUES (325, 324, '查看', NULL, 'exchangeList:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (326, 212, '骑手奖励制度', 'rewardSystem', NULL, 1, 'ordercenter', 0);
INSERT INTO `sys_menu` VALUES (327, 326, '查看', NULL, 'rewardSystem:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (328, 326, '添加', NULL, 'rewardSystem:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (329, 326, '修改', NULL, 'rewardSystem:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (330, 326, '删除', NULL, 'rewardSystem:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (331, 212, '超时记录', 'overtime', 'overtime', 1, 'order', 0);
INSERT INTO `sys_menu` VALUES (332, 331, '查看', NULL, 'overtime:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (333, 0, '外卖骑手调度', 'riderSchedulingJ', NULL, 1, 'dangdifill', 7);
INSERT INTO `sys_menu` VALUES (334, 333, '查看', NULL, 'riderSchedulingJ:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (335, 235, '查看', NULL, 'riderScheduling:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (336, 212, '推广申请', 'recruitList', NULL, 1, 'yonghul', 0);
INSERT INTO `sys_menu` VALUES (337, 336, '查看', NULL, 'recruitList:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (338, 336, '审核', NULL, 'recruitList:shenhe', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (339, 32, '修改信息', NULL, 'userList:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (340, 0, '发型师申请', 'country', NULL, 1, 'Files', 4);
INSERT INTO `sys_menu` VALUES (341, 340, '查看', NULL, 'country:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (342, 340, '添加', NULL, 'country:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (343, 340, '修改', NULL, 'country:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (344, 340, '删除', NULL, 'country:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (345, 0, '发型师管理', 'destination', NULL, 1, 'Avatar', 4);
INSERT INTO `sys_menu` VALUES (346, 345, '添加', NULL, 'destination:add', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (347, 345, '修改', NULL, 'destination:update', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (348, 345, '删除', NULL, 'destination:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (349, 345, '查看', NULL, 'destination:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (350, 0, '预约管理', 'travelProducts', NULL, 1, 'Calendar', 4);
INSERT INTO `sys_menu` VALUES (351, 350, '查看', NULL, 'travelProducts:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (352, 350, '添加', NULL, 'travelProducts:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (353, 350, '修改', NULL, 'travelProducts:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (354, 350, '删除', NULL, 'travelProducts:delete', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (355, 313, '查看', NULL, 'couponCard:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (356, 313, '添加', NULL, 'couponCard:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (357, 313, '修改', NULL, 'couponCard:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (358, 313, '删除', NULL, 'couponCard:delete', 2, NULL, 1);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(0) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', '超级管理员', 13, '2020-08-10 14:28:56');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(0) NULL DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(0) NULL DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1191 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '角色与菜单对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1079, 1, 40);
INSERT INTO `sys_role_menu` VALUES (1080, 1, 32);
INSERT INTO `sys_role_menu` VALUES (1081, 1, 46);
INSERT INTO `sys_role_menu` VALUES (1082, 1, 47);
INSERT INTO `sys_role_menu` VALUES (1083, 1, 202);
INSERT INTO `sys_role_menu` VALUES (1084, 1, 203);
INSERT INTO `sys_role_menu` VALUES (1085, 1, 276);
INSERT INTO `sys_role_menu` VALUES (1086, 1, 339);
INSERT INTO `sys_role_menu` VALUES (1087, 1, 34);
INSERT INTO `sys_role_menu` VALUES (1088, 1, 48);
INSERT INTO `sys_role_menu` VALUES (1089, 1, 49);
INSERT INTO `sys_role_menu` VALUES (1090, 1, 50);
INSERT INTO `sys_role_menu` VALUES (1091, 1, 208);
INSERT INTO `sys_role_menu` VALUES (1092, 1, 209);
INSERT INTO `sys_role_menu` VALUES (1093, 1, 210);
INSERT INTO `sys_role_menu` VALUES (1094, 1, 211);
INSERT INTO `sys_role_menu` VALUES (1095, 1, 35);
INSERT INTO `sys_role_menu` VALUES (1096, 1, 124);
INSERT INTO `sys_role_menu` VALUES (1097, 1, 145);
INSERT INTO `sys_role_menu` VALUES (1098, 1, 146);
INSERT INTO `sys_role_menu` VALUES (1099, 1, 148);
INSERT INTO `sys_role_menu` VALUES (1100, 1, 207);
INSERT INTO `sys_role_menu` VALUES (1101, 1, 277);
INSERT INTO `sys_role_menu` VALUES (1102, 1, 162);
INSERT INTO `sys_role_menu` VALUES (1103, 1, 163);
INSERT INTO `sys_role_menu` VALUES (1104, 1, 164);
INSERT INTO `sys_role_menu` VALUES (1105, 1, 165);
INSERT INTO `sys_role_menu` VALUES (1106, 1, 166);
INSERT INTO `sys_role_menu` VALUES (1107, 1, 167);
INSERT INTO `sys_role_menu` VALUES (1108, 1, 168);
INSERT INTO `sys_role_menu` VALUES (1109, 1, 169);
INSERT INTO `sys_role_menu` VALUES (1110, 1, 170);
INSERT INTO `sys_role_menu` VALUES (1111, 1, 171);
INSERT INTO `sys_role_menu` VALUES (1112, 1, 177);
INSERT INTO `sys_role_menu` VALUES (1113, 1, 178);
INSERT INTO `sys_role_menu` VALUES (1114, 1, 179);
INSERT INTO `sys_role_menu` VALUES (1115, 1, 180);
INSERT INTO `sys_role_menu` VALUES (1116, 1, 181);
INSERT INTO `sys_role_menu` VALUES (1117, 1, 205);
INSERT INTO `sys_role_menu` VALUES (1118, 1, 38);
INSERT INTO `sys_role_menu` VALUES (1119, 1, 78);
INSERT INTO `sys_role_menu` VALUES (1120, 1, 79);
INSERT INTO `sys_role_menu` VALUES (1121, 1, 80);
INSERT INTO `sys_role_menu` VALUES (1122, 1, 81);
INSERT INTO `sys_role_menu` VALUES (1123, 1, 340);
INSERT INTO `sys_role_menu` VALUES (1124, 1, 341);
INSERT INTO `sys_role_menu` VALUES (1125, 1, 342);
INSERT INTO `sys_role_menu` VALUES (1126, 1, 343);
INSERT INTO `sys_role_menu` VALUES (1127, 1, 344);
INSERT INTO `sys_role_menu` VALUES (1128, 1, 345);
INSERT INTO `sys_role_menu` VALUES (1129, 1, 346);
INSERT INTO `sys_role_menu` VALUES (1130, 1, 347);
INSERT INTO `sys_role_menu` VALUES (1131, 1, 348);
INSERT INTO `sys_role_menu` VALUES (1132, 1, 349);
INSERT INTO `sys_role_menu` VALUES (1133, 1, 350);
INSERT INTO `sys_role_menu` VALUES (1134, 1, 351);
INSERT INTO `sys_role_menu` VALUES (1135, 1, 352);
INSERT INTO `sys_role_menu` VALUES (1136, 1, 353);
INSERT INTO `sys_role_menu` VALUES (1137, 1, 354);
INSERT INTO `sys_role_menu` VALUES (1138, 1, 182);
INSERT INTO `sys_role_menu` VALUES (1139, 1, 183);
INSERT INTO `sys_role_menu` VALUES (1140, 1, 184);
INSERT INTO `sys_role_menu` VALUES (1141, 1, 185);
INSERT INTO `sys_role_menu` VALUES (1142, 1, 186);
INSERT INTO `sys_role_menu` VALUES (1143, 1, 271);
INSERT INTO `sys_role_menu` VALUES (1144, 1, 272);
INSERT INTO `sys_role_menu` VALUES (1145, 1, 273);
INSERT INTO `sys_role_menu` VALUES (1146, 1, 274);
INSERT INTO `sys_role_menu` VALUES (1147, 1, 275);
INSERT INTO `sys_role_menu` VALUES (1148, 1, 313);
INSERT INTO `sys_role_menu` VALUES (1149, 1, 355);
INSERT INTO `sys_role_menu` VALUES (1150, 1, 356);
INSERT INTO `sys_role_menu` VALUES (1151, 1, 357);
INSERT INTO `sys_role_menu` VALUES (1152, 1, 358);
INSERT INTO `sys_role_menu` VALUES (1153, 1, 187);
INSERT INTO `sys_role_menu` VALUES (1154, 1, 188);
INSERT INTO `sys_role_menu` VALUES (1155, 1, 189);
INSERT INTO `sys_role_menu` VALUES (1156, 1, 190);
INSERT INTO `sys_role_menu` VALUES (1157, 1, 191);
INSERT INTO `sys_role_menu` VALUES (1158, 1, 253);
INSERT INTO `sys_role_menu` VALUES (1159, 1, 254);
INSERT INTO `sys_role_menu` VALUES (1160, 1, 304);
INSERT INTO `sys_role_menu` VALUES (1161, 1, 305);
INSERT INTO `sys_role_menu` VALUES (1162, 1, 306);
INSERT INTO `sys_role_menu` VALUES (1163, 1, 307);
INSERT INTO `sys_role_menu` VALUES (1164, 1, 308);
INSERT INTO `sys_role_menu` VALUES (1165, 1, 309);
INSERT INTO `sys_role_menu` VALUES (1166, 1, 310);
INSERT INTO `sys_role_menu` VALUES (1167, 1, 311);
INSERT INTO `sys_role_menu` VALUES (1168, 1, 39);
INSERT INTO `sys_role_menu` VALUES (1169, 1, 82);
INSERT INTO `sys_role_menu` VALUES (1170, 1, 83);
INSERT INTO `sys_role_menu` VALUES (1171, 1, 2);
INSERT INTO `sys_role_menu` VALUES (1172, 1, 15);
INSERT INTO `sys_role_menu` VALUES (1173, 1, 16);
INSERT INTO `sys_role_menu` VALUES (1174, 1, 17);
INSERT INTO `sys_role_menu` VALUES (1175, 1, 18);
INSERT INTO `sys_role_menu` VALUES (1176, 1, 3);
INSERT INTO `sys_role_menu` VALUES (1177, 1, 19);
INSERT INTO `sys_role_menu` VALUES (1178, 1, 20);
INSERT INTO `sys_role_menu` VALUES (1179, 1, 21);
INSERT INTO `sys_role_menu` VALUES (1180, 1, 22);
INSERT INTO `sys_role_menu` VALUES (1181, 1, 4);
INSERT INTO `sys_role_menu` VALUES (1182, 1, 23);
INSERT INTO `sys_role_menu` VALUES (1183, 1, 24);
INSERT INTO `sys_role_menu` VALUES (1184, 1, 25);
INSERT INTO `sys_role_menu` VALUES (1185, 1, 26);
INSERT INTO `sys_role_menu` VALUES (1186, 1, -666666);
INSERT INTO `sys_role_menu` VALUES (1187, 1, 161);
INSERT INTO `sys_role_menu` VALUES (1188, 1, 255);
INSERT INTO `sys_role_menu` VALUES (1189, 1, 300);
INSERT INTO `sys_role_menu` VALUES (1190, 1, 1);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(0) NULL DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(0) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '1cc7f0f4e29524bfbfb2a299dde135e6ebad047b2c0ef70eceb7fbc198293927', 'YKJpTRPDurwTYVsIhd0P', 'root', '13800000000', 1, 1, '2016-11-11 11:11:11', NULL);

-- ----------------------------
-- Table structure for sys_user_address
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_address`;
CREATE TABLE `sys_user_address`  (
  `address_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户姓名',
  `user_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户电话',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户地址',
  `lng` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '经度',
  `lat` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '纬度',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '市',
  `county` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '区/县',
  `address_details` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '详细地址',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `is_default` int(0) NULL DEFAULT NULL COMMENT '默认地址 0：非默认   1：默认',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`address_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_address
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(0) NULL DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户与角色对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1, 1);
INSERT INTO `sys_user_role` VALUES (2, 13, 1);
INSERT INTO `sys_user_role` VALUES (3, 14, 1);
INSERT INTO `sys_user_role` VALUES (4, 15, 1);
INSERT INTO `sys_user_role` VALUES (5, 16, 1);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(0) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT 'token',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统用户Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------
INSERT INTO `sys_user_token` VALUES (1, '53ce58a087383bc6fc077e784c115408', '2026-05-01 01:49:51', '2025-04-30 13:49:51');

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '头像',
  `sex` int(0) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(0) NULL DEFAULT NULL COMMENT '年龄',
  `open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '微信小程序openId',
  `wx_open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '微信公众号openId',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '加密盐',
  `apple_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '苹果id',
  `sys_phone` int(0) NULL DEFAULT NULL COMMENT '手机类型 1安卓 2ios',
  `status` int(0) NULL DEFAULT 1 COMMENT '状态 1正常 2禁用',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '来源 APP 小程序  公众号',
  `client_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'app推送id',
  `is_send_msg` int(0) NULL DEFAULT NULL COMMENT '是否推送消息',
  `wx_img` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '微信提现图片',
  `user_type` int(0) NULL DEFAULT 0 COMMENT '用户类型 0未认证 1普通用户 2企业用户',
  `is_vip` int(0) NULL DEFAULT 0 COMMENT '是否是会员(0不是 1是)',
  `vip_end_time` datetime(0) NULL DEFAULT NULL COMMENT 'vip到期时间',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `invitation_code` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邀请码',
  `superior_invitation_code` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邀请人的邀请码',
  `id_card` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证号码',
  `is_shop` tinyint(0) NULL DEFAULT 0 COMMENT '是否店长 1=是 0=否',
  `is_hairdresser` tinyint(0) NULL DEFAULT 0 COMMENT '是否理发师 1=是 0=否',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------

-- ----------------------------
-- Table structure for user_coupon
-- ----------------------------
DROP TABLE IF EXISTS `user_coupon`;
CREATE TABLE `user_coupon`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `coupon_id` bigint(0) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券图片',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `min_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `status` int(0) NULL DEFAULT NULL COMMENT '优惠券状态 0正常  1已使用  2已失效',
  `expire_day` int(0) NULL DEFAULT NULL COMMENT '有效天数',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券过期时间',
  `use_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券使用时间',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券领取时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 176 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户优惠券表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_coupon
-- ----------------------------
INSERT INTO `user_coupon` VALUES (166, 27, 11, '满100可用', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/90b1164f37f51f10c92959c2e8f9cb01.png', 10.00, 100.00, 0, 30, '2026-01-26 14:50:55', NULL, '2026-02-25 14:50:55', NULL);
INSERT INTO `user_coupon` VALUES (167, 26, 11, '满100可用', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/90b1164f37f51f10c92959c2e8f9cb01.png', 10.00, 100.00, 0, 30, '2026-03-28 16:26:47', NULL, '2026-02-26 16:26:47', NULL);
INSERT INTO `user_coupon` VALUES (168, 21, 11, '满100可用', 'https://tcxx.xianmaxiong.com/file/uploadPath/2025/12/10/90b1164f37f51f10c92959c2e8f9cb01.png', 10.00, 100.00, 1, 30, '2026-03-28 16:32:30', NULL, '2026-02-26 16:32:30', NULL);
INSERT INTO `user_coupon` VALUES (169, 26, 10, '满200可用', '1.png', 50.00, 200.00, 0, 30, '2026-03-30 09:06:13', NULL, '2026-02-28 09:06:13', NULL);
INSERT INTO `user_coupon` VALUES (170, 27, 13, '新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/02/28/75a276b0-4baf-46ab-837c-bdd334b8fb7c.jpg', 5.00, 10.00, 0, 1, '2026-03-01 10:30:12', NULL, '2026-02-28 10:30:12', NULL);
INSERT INTO `user_coupon` VALUES (171, 21, 13, '新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/02/28/75a276b0-4baf-46ab-837c-bdd334b8fb7c.jpg', 5.00, 10.00, 0, 1, '2026-03-01 16:15:54', NULL, '2026-02-28 16:15:54', NULL);
INSERT INTO `user_coupon` VALUES (172, 21, 10, '满200可用', '1.png', 50.00, 200.00, 0, 30, '2026-03-30 16:15:56', NULL, '2026-02-28 16:15:56', NULL);
INSERT INTO `user_coupon` VALUES (174, 31, 13, '新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/02/28/75a276b0-4baf-46ab-837c-bdd334b8fb7c.jpg', 5.00, 10.00, 1, 1, '2026-03-03 17:13:07', NULL, '2026-03-02 17:13:07', NULL);
INSERT INTO `user_coupon` VALUES (175, 26, 13, '新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/02/28/75a276b0-4baf-46ab-837c-bdd334b8fb7c.jpg', 5.00, 10.00, 0, 1, '2026-03-04 14:29:01', NULL, '2026-03-03 14:29:01', NULL);

-- ----------------------------
-- Table structure for user_money
-- ----------------------------
DROP TABLE IF EXISTS `user_money`;
CREATE TABLE `user_money`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '钱包id',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '钱包金额',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '钱包密码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 30 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money
-- ----------------------------

-- ----------------------------
-- Table structure for user_money_details
-- ----------------------------
DROP TABLE IF EXISTS `user_money_details`;
CREATE TABLE `user_money_details`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '钱包详情id',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(0) NULL DEFAULT NULL COMMENT '邀请用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `classify` int(0) NULL DEFAULT NULL COMMENT '用途 1购买会员 2支付订单 3充值余额 4提现',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型 1增加 2减少',
  `state` int(0) NULL DEFAULT 1 COMMENT '状态 1待支付 2已到账 3取消',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '内容',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `user_level` int(0) NULL DEFAULT NULL COMMENT '1一级 2二级',
  `relation_id` int(0) NULL DEFAULT NULL COMMENT '关联id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 258 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money_details
-- ----------------------------

-- ----------------------------
-- Table structure for user_vip
-- ----------------------------
DROP TABLE IF EXISTS `user_vip`;
CREATE TABLE `user_vip`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `vip_info_id` bigint(0) NOT NULL COMMENT '会员id',
  `vip_type` int(0) NULL DEFAULT NULL COMMENT '会员类型 0:月 1:季 2:年',
  `status` tinyint(1) NULL DEFAULT NULL COMMENT '状态: 1: 正常 2: 已过期',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户会员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_vip
-- ----------------------------

-- ----------------------------
-- Table structure for verify_code
-- ----------------------------
DROP TABLE IF EXISTS `verify_code`;
CREATE TABLE `verify_code`  (
  `id` bigint(0) NOT NULL COMMENT 'id',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '手机号',
  `code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '验证码',
  `status` tinyint(1) NOT NULL COMMENT '状态 1: 未使用 2: 已使用',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of verify_code
-- ----------------------------

-- ----------------------------
-- Table structure for vip_equity
-- ----------------------------
DROP TABLE IF EXISTS `vip_equity`;
CREATE TABLE `vip_equity`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '权益名称',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '权益图片',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '会员权益' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_equity
-- ----------------------------
INSERT INTO `vip_equity` VALUES (1, '专项VIP服务', 'https://lfd.xianmaxiong.com/upload/2026/02/28/0ac902e2-b7a9-4af2-abd8-cb36a2f464fb.png', '2025-07-09 14:34:31', '2026-02-28 16:37:36');
INSERT INTO `vip_equity` VALUES (2, 'VIP标识', 'https://lfd.xianmaxiong.com/upload/2026/02/28/643e0335-26fe-4716-be5f-171772d241a8.png', '2025-07-09 14:35:00', '2026-02-28 16:37:28');
INSERT INTO `vip_equity` VALUES (3, '专属客服', 'https://lfd.xianmaxiong.com/upload/2026/02/28/0f625980-ebe2-41eb-9389-f4469f22a7dc.png', '2025-07-09 14:35:10', '2026-02-28 16:38:27');
INSERT INTO `vip_equity` VALUES (4, '生日7.8折剪发', 'https://lfd.xianmaxiong.com/upload/2026/02/28/25cb0cdd-3a25-4b00-9e23-274b302517de.png', '2025-07-09 14:35:24', '2026-02-28 16:38:18');
INSERT INTO `vip_equity` VALUES (5, '洗剪吹烫染8.5折', 'https://lfd.xianmaxiong.com/upload/2026/02/28/8ebf115e-3d3d-4d51-9608-13c4f5231898.png', '2025-07-09 14:35:33', '2026-02-28 16:38:07');
INSERT INTO `vip_equity` VALUES (6, '首单立减10元', 'https://lfd.xianmaxiong.com/upload/2026/02/28/73ea26e4-9e5d-4592-8562-c29a1165b768.png', '2025-07-09 14:35:47', '2026-02-28 16:37:56');

-- ----------------------------
-- Table structure for vip_info
-- ----------------------------
DROP TABLE IF EXISTS `vip_info`;
CREATE TABLE `vip_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '会员名称',
  `type` int(0) NULL DEFAULT NULL COMMENT '会员类型0:月 1:季 2:年',
  `price` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员折扣',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `original_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '原价',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '会员信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_info
-- ----------------------------
INSERT INTO `vip_info` VALUES (9, '月会员', 1, 0.01, 0.90, '2025-07-09 14:36:38', NULL, 100.00);
INSERT INTO `vip_info` VALUES (10, '季会员', 2, 20.00, 0.80, '2025-07-09 14:36:52', '2026-02-28 09:33:06', 200.00);
INSERT INTO `vip_info` VALUES (11, '年会员', 3, 1000.00, 0.50, '2025-07-09 14:37:07', '2026-02-28 09:32:50', 300.00);

-- ----------------------------
-- Table structure for withdrawal
-- ----------------------------
DROP TABLE IF EXISTS `withdrawal`;
CREATE TABLE `withdrawal`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '申请提现ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `amount` decimal(12, 2) NOT NULL COMMENT '提现金额',
  `out_amount` decimal(12, 2) NOT NULL COMMENT '实际到账金额',
  `service_fee` decimal(12, 2) NOT NULL COMMENT '平台服务费',
  `out_time` datetime(0) NULL DEFAULT NULL COMMENT '转账时间',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '订单编号',
  `state` tinyint(0) NOT NULL DEFAULT 0 COMMENT '状态: 0 待转账, 1 成功, -1 退款',
  `refund` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '退款原因',
  `type` tinyint(0) NOT NULL COMMENT '提现方式: 1 支付宝, 2 微信',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '申请时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `user_type` int(0) NULL DEFAULT NULL COMMENT '1=用户 2=店铺',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '店铺ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '提现记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of withdrawal
-- ----------------------------

-- ----------------------------
-- Table structure for withdrawal_account
-- ----------------------------
DROP TABLE IF EXISTS `withdrawal_account`;
CREATE TABLE `withdrawal_account`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `account_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '账户名称',
  `account_number` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '账户账号',
  `type` tinyint(0) NOT NULL COMMENT '账户类型: 1 支付宝, 2 微信',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '提现账号' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of withdrawal_account
-- ----------------------------
INSERT INTO `withdrawal_account` VALUES (6, 26, '微信', 'https://lfd.xianmaxiong.com/upload/2026/02/28/4333f1de-40de-4214-801b-9a4adc563ca0.png', 2, '2026-02-28 17:39:30', '2026-02-28 09:39:30');

SET FOREIGN_KEY_CHECKS = 1;
