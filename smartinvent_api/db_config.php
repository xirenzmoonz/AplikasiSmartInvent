<?php
// Set reporting to avoid messy fatal errors on PHP 8.1+
mysqli_report(MYSQLI_REPORT_OFF);

$host = "localhost:1708";
$user = "root";
$pass = "";
$db   = "smart_invent_db";

$conn = @new mysqli($host, $user, $pass, $db);

header('Access-Control-Allow-Origin: *');
header('Access-Control-Allow-Methods: GET, POST, OPTIONS');
header('Access-Control-Allow-Headers: Content-Type, Authorization, X-Requested-With');

if ($_SERVER['REQUEST_METHOD'] == 'OPTIONS') {
    exit;
}

if ($conn->connect_error) {
    header('Content-Type: application/json');
    // Send empty JSON to prevent app crash when server is down
    echo json_encode([]);
    exit;
}
?>
