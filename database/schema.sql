-- ============================================
-- 校园快递代收管理系统 数据库建表脚本
-- 数据库: campus_express
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS campus_express 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

USE campus_express;

-- ============================================
-- 1. 快递员表 (courier)
-- ============================================
DROP TABLE IF EXISTS courier;
CREATE TABLE courier (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    courier_no VARCHAR(20) NOT NULL UNIQUE COMMENT '快递员编号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    phone VARCHAR(20) COMMENT '联系电话',
    id_card VARCHAR(20) COMMENT '身份证号',
    express_company VARCHAR(50) COMMENT '所属快递公司',
    work_area VARCHAR(100) COMMENT '负责区域',
    status VARCHAR(20) DEFAULT '正常' COMMENT '状态：正常/禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_courier_no (courier_no),
    INDEX idx_phone (phone),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='快递员表';

-- ============================================
-- 2. 学生表 (student)
-- ============================================
DROP TABLE IF EXISTS student;
CREATE TABLE student (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    student_no VARCHAR(20) NOT NULL UNIQUE COMMENT '学号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    phone VARCHAR(20) COMMENT '联系电话',
    dormitory VARCHAR(100) COMMENT '宿舍号',
    major VARCHAR(100) COMMENT '专业',
    grade VARCHAR(20) COMMENT '年级',
    status VARCHAR(20) DEFAULT '正常' COMMENT '状态：正常/禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_student_no (student_no),
    INDEX idx_phone (phone),
    INDEX idx_name (name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- ============================================
-- 3. 快递表 (express)
-- ============================================
DROP TABLE IF EXISTS express;
CREATE TABLE express (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    express_no VARCHAR(50) NOT NULL UNIQUE COMMENT '快递单号',
    sender_name VARCHAR(50) COMMENT '发件人姓名',
    sender_phone VARCHAR(20) COMMENT '发件人电话',
    receiver_name VARCHAR(50) NOT NULL COMMENT '收件人姓名',
    receiver_phone VARCHAR(20) NOT NULL COMMENT '收件人电话',
    receiver_address VARCHAR(200) COMMENT '收件人地址',
    express_company VARCHAR(50) NOT NULL COMMENT '快递公司',
    package_type VARCHAR(20) COMMENT '快递类型：文件/包裹/大件/生鲜',
    weight DECIMAL(10,2) COMMENT '重量(kg)',
    inbound_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '入库时间',
    outbound_time DATETIME COMMENT '出库时间',
    status VARCHAR(20) DEFAULT '待取件' COMMENT '状态：待取件/已取件',
    pickup_code VARCHAR(20) COMMENT '取件码',
    cabinet_no VARCHAR(20) COMMENT '柜子编号',
    courier_id BIGINT COMMENT '快递员ID',
    courier_name VARCHAR(50) COMMENT '快递员姓名',
    remarks VARCHAR(500) COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_express_no (express_no),
    INDEX idx_receiver_name (receiver_name),
    INDEX idx_receiver_phone (receiver_phone),
    INDEX idx_status (status),
    INDEX idx_pickup_code (pickup_code),
    INDEX idx_inbound_time (inbound_time),
    INDEX idx_outbound_time (outbound_time),
    INDEX idx_courier_id (courier_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='快递表';

-- ============================================
-- 插入测试数据
-- ============================================

-- 快递员测试数据
INSERT INTO courier (courier_no, name, phone, id_card, express_company, work_area, status) VALUES
('C001', '张三', '13800138001', '110101199001011234', '顺丰速运', '东区宿舍', '正常'),
('C002', '李四', '13800138002', '110101199002022345', '中通快递', '西区宿舍', '正常'),
('C003', '王五', '13800138003', '110101199003033456', '圆通速递', '南区宿舍', '正常');

-- 学生测试数据
INSERT INTO student (student_no, name, phone, dormitory, major, grade, status) VALUES
('S2021001', '小明', '13900139001', '东区1号楼301室', '计算机科学与技术', '2021级', '正常'),
('S2021002', '小红', '13900139002', '东区2号楼402室', '软件工程', '2021级', '正常'),
('S2022001', '小华', '13900139003', '西区1号楼201室', '数据科学与大数据技术', '2022级', '正常'),
('S2022002', '小丽', '13900139004', '西区2号楼503室', '人工智能', '2022级', '正常');

-- 快递测试数据
INSERT INTO express (express_no, sender_name, sender_phone, receiver_name, receiver_phone, receiver_address, express_company, package_type, weight, status, pickup_code, cabinet_no, courier_id, courier_name) VALUES
('SF1234567890123', '王先生', '13700137001', '小明', '13900139001', '东区1号楼301室', '顺丰速运', '包裹', 2.5, '待取件', '123456', 'A-01-01', 1, '张三'),
('ZT9876543210987', '李女士', '13700137002', '小红', '13900139002', '东区2号楼402室', '中通快递', '文件', 0.5, '待取件', '234567', 'A-01-02', 2, '李四'),
('YT4567890123456', '赵先生', '13700137003', '小华', '13900139003', '西区1号楼201室', '圆通速递', '大件', 5.2, '已取件', '345678', 'B-01-01', 3, '王五'),
('JD7890123456789', '刘女士', '13700137004', '小丽', '13900139004', '西区2号楼503室', '京东物流', '生鲜', 3.0, '待取件', '456789', 'C-01-01', NULL, NULL);
