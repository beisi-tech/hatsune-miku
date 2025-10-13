/*
 Navicat Premium Data Transfer

 Source Server         : 192.168.45.132_3306
 Source Server Type    : MySQL
 Source Server Version : 80030
 Source Host           : 192.168.45.132:3306
 Source Schema         : ar_music

 Target Server Type    : MySQL
 Target Server Version : 80030
 File Encoding         : 65001

 Date: 10/10/2025 21:30:24
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ar_action_counts
-- ----------------------------
DROP TABLE IF EXISTS `ar_action_counts`;
CREATE TABLE `ar_action_counts`  (
  `business_id` int NOT NULL COMMENT '业务ID，用于区分不同业务场景',
  `message_id` int NOT NULL COMMENT '实体ID',
  `type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '业务类型',
  `like_count` int NOT NULL DEFAULT 0 COMMENT '点赞数',
  `dislike_count` int NOT NULL DEFAULT 0 COMMENT '点踩数',
  `favorite_count` int NOT NULL DEFAULT 0 COMMENT '收藏数',
  `click_count` int NOT NULL DEFAULT 0 COMMENT '点击量',
  `play_count` int NOT NULL DEFAULT 0 COMMENT '播放量',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  UNIQUE INDEX `idx_m_b_t`(`business_id` ASC, `message_id` ASC, `type` ASC) USING BTREE,
  INDEX `idx_message`(`message_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '实体聚合计数表（点赞/点踩/收藏）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_album_author
-- ----------------------------
DROP TABLE IF EXISTS `ar_album_author`;
CREATE TABLE `ar_album_author`  (
  `album_id` int NOT NULL,
  `author_id` int NOT NULL,
  INDEX `idx_album_author`(`album_id` ASC, `author_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_album_comment
-- ----------------------------
DROP TABLE IF EXISTS `ar_album_comment`;
CREATE TABLE `ar_album_comment`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '评论id',
  `parent_id` int NOT NULL DEFAULT 0 COMMENT '父评论id（为空表示根评论）',
  `root_id` int NOT NULL DEFAULT 0,
  `message_id` int NOT NULL COMMENT '评论实体id',
  `content` json NOT NULL COMMENT '评论正文',
  `user_id` int NOT NULL COMMENT '发布人id',
  `like` int NOT NULL DEFAULT 0 COMMENT '点赞数',
  `dislike` int NOT NULL DEFAULT 0 COMMENT '点踩数',
  `status` tinyint NOT NULL DEFAULT 2 COMMENT '评论状态 1-已审核， 2 - 待审核，3-删除4- 屏蔽（审核未通过）',
  `is_top` tinyint NOT NULL DEFAULT 0 COMMENT '评论属性bitmap（置顶/精华/UP主赞等）',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_message`(`message_id` ASC, `create_time` ASC) USING BTREE COMMENT '按评论区查询评论列表，结合时间排序',
  INDEX `idx_parent`(`parent_id` ASC, `create_time` ASC) USING BTREE COMMENT '按父评论查子评论列表',
  INDEX `idx_user`(`user_id` ASC, `create_time` ASC) USING BTREE COMMENT '按用户查询评论记录',
  INDEX `idx_status`(`status` ASC) USING BTREE COMMENT '按状态筛选评论（比如只取正常评论）'
) ENGINE = InnoDB AUTO_INCREMENT = 74 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '评论表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_album_info
-- ----------------------------
DROP TABLE IF EXISTS `ar_album_info`;
CREATE TABLE `ar_album_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '编号',
  `circle_id` int NOT NULL COMMENT '社群Id',
  `album_title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '标题',
  `age_rating` int NOT NULL COMMENT '年龄分级',
  `rj_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'RJ号',
  `cover_url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '专辑封面原图，尺寸不固定，最大尺寸为960*960（像素）',
  `hot_score` decimal(5, 2) NULL DEFAULT NULL,
  `complete_rate` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '专辑评分',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 54305 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '专辑信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_album_tags
-- ----------------------------
DROP TABLE IF EXISTS `ar_album_tags`;
CREATE TABLE `ar_album_tags`  (
  `album_id` int NOT NULL,
  `tag_id` int NOT NULL,
  `status` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标签状态：0601=持久化（被用户普遍赞同), 0602=持久化低原度 0603 = 否决',
  UNIQUE INDEX `idx_a_t`(`album_id` ASC, `tag_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_author
-- ----------------------------
DROP TABLE IF EXISTS `ar_author`;
CREATE TABLE `ar_author`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '作者ID（主键）',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '作者名称',
  `bio` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '作者简介（bio=biography）',
  `work_count` int NULL DEFAULT 0 COMMENT '作品数量',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像',
  `created_at` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_name`(`name` ASC) USING BTREE COMMENT '作者名称索引（方便搜索）'
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '作者表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_behavior_weight
-- ----------------------------
DROP TABLE IF EXISTS `ar_behavior_weight`;
CREATE TABLE `ar_behavior_weight`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键',
  `behavior` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '行为类型，如点赞/收藏/分享',
  `weight` decimal(10, 2) NOT NULL COMMENT '行为权重值',
  `is_del` tinyint NOT NULL DEFAULT 0,
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `behavior`(`behavior` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '行为权重配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_circles_info
-- ----------------------------
DROP TABLE IF EXISTS `ar_circles_info`;
CREATE TABLE `ar_circles_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '社群ID',
  `circle_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '社群名称',
  `circle_desc` varchar(70) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '社群简介',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态（0-禁用，1-正常）',
  `work_count` int UNSIGNED NULL DEFAULT 0 COMMENT '作品数量',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '社群信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_entity_type_dict
-- ----------------------------
DROP TABLE IF EXISTS `ar_entity_type_dict`;
CREATE TABLE `ar_entity_type_dict`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '实体类型id',
  `type_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '类型名称，如标签/作者/社团',
  `type_table` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '对应的表名',
  `recalled_count` int NOT NULL COMMENT '召回系数',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '实体类型字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_hot_recommend
-- ----------------------------
DROP TABLE IF EXISTS `ar_hot_recommend`;
CREATE TABLE `ar_hot_recommend`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `message_id` int NOT NULL COMMENT '对应业务主键ID，如专辑ID、音频ID',
  `hot_score` decimal(5, 2) NOT NULL DEFAULT 0.00 COMMENT '热度分值',
  `rank_index` int NULL DEFAULT NULL COMMENT '当前榜单排名',
  `term` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'daily' COMMENT '榜单类型（day=日榜，week=周榜，month=月榜）',
  `rank_date` date NOT NULL COMMENT '统计日期',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '是否启用 1=启用 0=禁用',
  `created_at` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '热门推荐表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_storage_config
-- ----------------------------
DROP TABLE IF EXISTS `ar_storage_config`;
CREATE TABLE `ar_storage_config`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '配置id',
  `type` enum('local','minio','oss','obs') CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '存储类型(\'local\',\'minio\',\'oss\',\'obs\')',
  `endpoint` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '访问地址',
  `access_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户名',
  `secret_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '密码',
  `bucket` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '桶',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `status+name`(`access_key` ASC) USING BTREE,
  INDEX `name`(`access_key` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_subtitles
-- ----------------------------
DROP TABLE IF EXISTS `ar_subtitles`;
CREATE TABLE `ar_subtitles`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `album_id` int NOT NULL COMMENT '关联专辑ID',
  `track_id` int NULL DEFAULT NULL COMMENT '关联的歌曲ID',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '字幕文件名（如xxx.lrc）',
  `file_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '字幕文件存储路径（如果文件存在服务器）',
  `file_format` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'lrc' COMMENT '字幕文件格式（lrc、srt等）',
  `file_size` int NULL DEFAULT NULL COMMENT '文件大小（字节）',
  `created_at` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '上传时间',
  `updated_at` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `version` int NULL DEFAULT 1 COMMENT '版本号（方便后续替换）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 73 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字幕文件表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_system_admin
-- ----------------------------
DROP TABLE IF EXISTS `ar_system_admin`;
CREATE TABLE `ar_system_admin`  (
  `id` smallint UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '后台管理员表ID',
  `account` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '后台管理员账号',
  `pwd` char(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '后台管理员密码',
  `roles` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '后台管理员角色列表',
  `real_name` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '后台管理员姓名',
  `last_ip` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '后台管理员最后一次登录ip',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '后台管理员最后一次登录时间',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '后台管理员添加时间',
  `login_count` int UNSIGNED NOT NULL DEFAULT 0 COMMENT '登录次数',
  `status` tinyint UNSIGNED NOT NULL DEFAULT 1 COMMENT '后台管理员状态 1有效0无效',
  `is_del` tinyint UNSIGNED NOT NULL DEFAULT 0,
  `phone` varchar(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `is_sms` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '是否接收短信',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `account`(`account` ASC) USING BTREE,
  INDEX `status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '后台管理员表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_system_menu
-- ----------------------------
DROP TABLE IF EXISTS `ar_system_menu`;
CREATE TABLE `ar_system_menu`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `pid` int UNSIGNED NOT NULL DEFAULT 0 COMMENT '父级ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '名称',
  `path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '路径参数',
  `component` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `perms` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `sort` int NOT NULL DEFAULT 99999 COMMENT '排序',
  `is_delte` tinyint UNSIGNED NULL DEFAULT 0 COMMENT '是否删除',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 470 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '系统菜单表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_system_meta
-- ----------------------------
DROP TABLE IF EXISTS `ar_system_meta`;
CREATE TABLE `ar_system_meta`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '菜单拓展属性ID',
  `menu_id` int NOT NULL COMMENT '关联的菜单ID',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标题（支持i18n key或直接文本）',
  `icon` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '图标编码（如iconfont的Unicode）',
  `show_badge` tinyint(1) NULL DEFAULT 0 COMMENT '是否显示徽章',
  `show_text_badge` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文本徽章内容（如Hot/New）',
  `is_hide` tinyint(1) NULL DEFAULT 0 COMMENT '是否在菜单中隐藏',
  `is_hide_tab` tinyint(1) NULL DEFAULT 0 COMMENT '是否在标签页中隐藏',
  `is_full_page` tinyint(1) NULL DEFAULT 0 COMMENT '是否全屏页面',
  `link` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '外部链接地址',
  `is_iframe` tinyint(1) NULL DEFAULT 0 COMMENT '是否iframe嵌入',
  `keep_alive` tinyint(1) NULL DEFAULT 0 COMMENT '是否缓存页面',
  `fixed_tab` tinyint(1) NULL DEFAULT 0 COMMENT '是否固定标签页',
  `perms` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `menu_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '类型，M-目录，C-菜单，A-按钮，I-内嵌，P-外链',
  `active_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '激活菜单路径，用于没有在侧边栏的页面',
  `is_delete` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_route_id`(`menu_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 246 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '路由扩展属性表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_system_role
-- ----------------------------
DROP TABLE IF EXISTS `ar_system_role`;
CREATE TABLE `ar_system_role`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '身份管理id',
  `role_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '身份管理名称',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '角色描述',
  `status` tinyint UNSIGNED NOT NULL DEFAULT 1 COMMENT '状态',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '身份管理表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_system_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `ar_system_role_menu`;
CREATE TABLE `ar_system_role_menu`  (
  `rid` int NOT NULL COMMENT '角色id',
  `menu_id` int NOT NULL COMMENT '权限id',
  PRIMARY KEY (`rid`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '角色菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_tag_info
-- ----------------------------
DROP TABLE IF EXISTS `ar_tag_info`;
CREATE TABLE `ar_tag_info`  (
  `id` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '主键，标签的唯一标识符',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '标签名称（字符串，必填）',
  `num` int UNSIGNED NOT NULL COMMENT '含此标签的内容数',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '标签创建时间戳',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '标签最后更新时间戳',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 103 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_tag_stat
-- ----------------------------
DROP TABLE IF EXISTS `ar_tag_stat`;
CREATE TABLE `ar_tag_stat`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `tag_id` int NOT NULL DEFAULT 0 COMMENT '标签id',
  `album_id` int NOT NULL COMMENT '专辑id',
  `stat_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '统计类型：0501-点赞量 0502-点踩量 ',
  `stat_num` int UNSIGNED NOT NULL COMMENT '统计数目',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_album_id`(`tag_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 106 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '专辑统计' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_track_info
-- ----------------------------
DROP TABLE IF EXISTS `ar_track_info`;
CREATE TABLE `ar_track_info`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `album_id` int NOT NULL DEFAULT 0 COMMENT '专辑id',
  `track_title` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '声音标题',
  `order_num` int NOT NULL DEFAULT 0 COMMENT '声音在专辑中的排序值，从1开始依次递增，值越小排序越前',
  `cover_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '声音封面图url',
  `media_duration` decimal(10, 2) NOT NULL DEFAULT 0.00 COMMENT '声音媒体时长，单位秒',
  `status` char(4) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '声音状态 0501-审核通过 0502\"-审核不通过',
  `completed_view_rate` decimal(5, 2) NOT NULL DEFAULT 0.00 COMMENT '单曲完播率',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NOT NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_album_id`(`album_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 150 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '声音信息' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_track_rate
-- ----------------------------
DROP TABLE IF EXISTS `ar_track_rate`;
CREATE TABLE `ar_track_rate`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `track_id` int NOT NULL,
  `media_file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `media_file_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `media_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `media_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `media_size` bigint NULL DEFAULT NULL,
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 122 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_upload_file
-- ----------------------------
DROP TABLE IF EXISTS `ar_upload_file`;
CREATE TABLE `ar_upload_file`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `upload_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分片上传的uploadId',
  `file_identifier` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件唯一标识（md5）',
  `file_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件名',
  `object_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件的key',
  `total_size` bigint NOT NULL COMMENT '文件大小（byte）',
  `chunk_size` bigint NOT NULL COMMENT '每个分片大小（byte）',
  `chunk_num` int NOT NULL COMMENT '分片数量',
  `is_finish` int NOT NULL COMMENT '是否已完成上传(完成合并),1是0否',
  `content_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '文件类型',
  `access_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '访问地址',
  `download_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '下载地址',
  `create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建时间',
  `storage_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '上传类型',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uq_file_identifier`(`file_identifier` ASC) USING BTREE,
  UNIQUE INDEX `uq_upload_id`(`upload_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 113 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '上传文件记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_user
-- ----------------------------
DROP TABLE IF EXISTS `ar_user`;
CREATE TABLE `ar_user`  (
  `uid` int UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `account` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '用户账号',
  `pwd` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户密码',
  `real_name` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '真实姓名',
  `birthday` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '生日',
  `card_id` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '身份证号码',
  `mark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户备注',
  `nickname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户昵称',
  `avatar` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '用户头像',
  `phone` char(15) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号码',
  `add_ip` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '添加ip',
  `last_ip` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT '' COMMENT '最后一次登录ip',
  `user_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL DEFAULT '' COMMENT '用户类型',
  `created_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `last_login_time` timestamp NULL DEFAULT NULL COMMENT '最后一次登录时间',
  `clean_time` timestamp NULL DEFAULT NULL COMMENT '清除时间',
  `status` tinyint(1) NULL DEFAULT NULL COMMENT '是否被封禁\r\n',
  PRIMARY KEY (`uid`) USING BTREE,
  UNIQUE INDEX `account`(`account` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Table structure for ar_user_action
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_action`;
CREATE TABLE `ar_user_action`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `uid` int NOT NULL COMMENT '用户ID',
  `message_id` int UNSIGNED NOT NULL COMMENT '被操作的实体ID',
  `action_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '操作类型：0501=点赞，0502=点踩，0503=收藏',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=有效，0=取消',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_mid_message_action`(`uid` ASC, `message_id` ASC, `action_type` ASC) USING BTREE,
  INDEX `idx_message`(`message_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 67 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户行为记录表（点赞/点踩/收藏）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_user_entity_weight
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_entity_weight`;
CREATE TABLE `ar_user_entity_weight`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `uid` int NOT NULL COMMENT '用户id',
  `entity_type` int NOT NULL COMMENT '维度类型：1=标签, 2=作者, 3=社团',
  `entity_id` int NOT NULL COMMENT '实体主键id',
  `weight` decimal(10, 4) NOT NULL DEFAULT 0.0000 COMMENT '累计权重',
  `last_update` bigint NULL DEFAULT NULL,
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uniq_uid_entity`(`uid` ASC, `entity_type` ASC, `entity_id` ASC) USING BTREE,
  INDEX `idx_uid`(`uid` ASC) USING BTREE,
  INDEX `idx_entity`(`entity_type` ASC, `entity_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 60000300012 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户权重记录表（用户画像）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_user_favorite
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_favorite`;
CREATE TABLE `ar_user_favorite`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '收藏夹ID',
  `uid` int NOT NULL COMMENT '用户ID，谁创建的收藏夹',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '收藏夹名称',
  `cover_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '收藏夹封面',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '收藏夹描述',
  `capacity` int NOT NULL COMMENT '收藏夹容量 ， 默认收藏夹无容量限制',
  `is_default` tinyint NOT NULL DEFAULT 0 COMMENT '是否默认收藏夹：1=是，0=否',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_mid`(`uid` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户收藏夹表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_user_favorite_record
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_favorite_record`;
CREATE TABLE `ar_user_favorite_record`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '收藏记录ID',
  `uid` int NOT NULL COMMENT '用户ID',
  `folder_id` int NOT NULL COMMENT '收藏夹ID',
  `message_id` int NOT NULL COMMENT '被收藏的实体ID',
  `sort` int NOT NULL COMMENT '排序',
  `status` tinyint NOT NULL DEFAULT 1 COMMENT '状态：1=收藏，0=取消收藏',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_folder`(`folder_id` ASC) USING BTREE,
  INDEX `idx_message`(`message_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1257 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户收藏记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_user_track_playback
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_track_playback`;
CREATE TABLE `ar_user_track_playback`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  `track_id` int NOT NULL,
  `complete_rate` decimal(5, 2) NOT NULL COMMENT '播放比例',
  `play_time` int NOT NULL DEFAULT 0,
  `is_completed` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否完播',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uniq_user_audio`(`user_id` ASC, `track_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 145 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ar_user_visit_record
-- ----------------------------
DROP TABLE IF EXISTS `ar_user_visit_record`;
CREATE TABLE `ar_user_visit_record`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `date` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '日期',
  `uid` int NULL DEFAULT NULL COMMENT '用户uid',
  `visit_type` int NULL DEFAULT NULL COMMENT '访问类型',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `date`(`date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 70 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户访问记录表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Procedure structure for insert_album_info_fixed
-- ----------------------------
DROP PROCEDURE IF EXISTS `insert_album_info_fixed`;
delimiter ;;
CREATE PROCEDURE `insert_album_info_fixed`()
BEGIN
    DECLARE i INT DEFAULT 1;
    DECLARE r INT;
    WHILE i <= 300 DO
        SET r = FLOOR(1 + RAND()*3); -- age_rating 1~3
        INSERT INTO ar_album_info 
        (circle_id, album_title, age_rating, rj_code, cover_url, quality_score, created_at, updated_at, is_deleted)
        VALUES (
            10,
            CONCAT('专辑标题 ', i),
            r,
            CONCAT('RJ', LPAD(i,9,'0')),
            'http://192.168.45.132:9001/audio/images/20250831/0413732b2e4cac255316f647815c758c.jpg',
            ROUND(4 + RAND(), 1),
            NOW(),
            NOW(),
            0
        );
        SET i = i + 1;
    END WHILE;
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
