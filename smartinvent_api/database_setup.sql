-- Script SQL untuk Database SmartInvent (MySQL)

-- 1. Membuat Database
CREATE DATABASE IF NOT EXISTS smart_invent_db;
USE smart_invent_db;

-- 2. Membuat Tabel Network Devices
CREATE TABLE IF NOT EXISTS network_devices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    type VARCHAR(100) NOT NULL,
    location VARCHAR(255) NOT NULL,
    status VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Membuat Tabel IP Addresses
CREATE TABLE IF NOT EXISTS ip_addresses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    address VARCHAR(45) NOT NULL UNIQUE,
    deviceId INT DEFAULT NULL,
    status VARCHAR(50) NOT NULL, -- Available, Used, Reserved
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (deviceId) REFERENCES network_devices(id) ON DELETE SET NULL
);

-- 4. Contoh Data Awal (Optional)
INSERT INTO network_devices (name, type, location, status) VALUES
('Core-Router-01', 'Router', 'Data Center Room A', 'Online'),
('Switch-L3-Floor2', 'Switch', 'IT Room Floor 2', 'Online');

INSERT INTO ip_addresses (address, status, description) VALUES
('192.168.1.1', 'Used', 'Gateway Router'),
('192.168.1.2', 'Available', 'Free Pool');
