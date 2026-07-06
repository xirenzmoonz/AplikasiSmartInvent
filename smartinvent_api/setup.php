<?php
$host = "localhost:1708";
$user = "root";
$pass = "";
$conn = @new mysqli($host, $user, $pass);
$conn->query("CREATE DATABASE IF NOT EXISTS smart_invent_db");
$conn->select_db("smart_invent_db");
$conn->query("CREATE TABLE IF NOT EXISTS network_devices (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(255), type VARCHAR(100), location VARCHAR(255), status VARCHAR(50))");
$conn->query("CREATE TABLE IF NOT EXISTS ip_addresses (id INT AUTO_INCREMENT PRIMARY KEY, address VARCHAR(45) UNIQUE, deviceId INT, status VARCHAR(50), description TEXT)");
echo "Database & Tables Ready!";
?>
