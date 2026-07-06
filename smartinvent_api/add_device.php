<?php
ob_start();
include 'db_config.php';

$input = file_get_contents('php://input');
$data = json_decode($input, true);
$response = ["status" => "error", "message" => "Unknown error"];

if(!empty($data['name'])) {
    $name = $conn->real_escape_string($data['name']);
    $type = $conn->real_escape_string($data['type']);
    $location = $conn->real_escape_string($data['location']);
    $status = $conn->real_escape_string($data['status']);

    $sql = "INSERT INTO network_devices (name, type, location, status)
            VALUES ('$name', '$type', '$location', '$status')
            ON DUPLICATE KEY UPDATE
            type = VALUES(type),
            location = VALUES(location),
            status = VALUES(status)";

    if ($conn->query($sql) === TRUE) {
        $response = ["status" => "success", "id" => $conn->insert_id];
    } else {
        $response = ["status" => "error", "message" => $conn->error];
    }
} else {
    $response = ["status" => "error", "message" => "Name is required"];
}

$conn->close();
ob_end_clean();
header('Content-Type: application/json');
echo json_encode($response);
?>
