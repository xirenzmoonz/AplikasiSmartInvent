<?php
ob_start();
include 'db_config.php';

$input = file_get_contents('php://input');
$data = json_decode($input, true);
$response = ["status" => "error", "message" => "Unknown error"];

if(!empty($data['address'])) {
    $address = $conn->real_escape_string($data['address']);
    $status = $conn->real_escape_string($data['status']);
    $desc = $conn->real_escape_string($data['description']);
    $deviceId = isset($data['deviceId']) && $data['deviceId'] !== null ? (int)$data['deviceId'] : "NULL";

    $sql = "INSERT INTO ip_addresses (address, status, description, deviceId)
            VALUES ('$address', '$status', '$desc', $deviceId)
            ON DUPLICATE KEY UPDATE
            status = VALUES(status),
            description = VALUES(description),
            deviceId = VALUES(deviceId)";

    if ($conn->query($sql) === TRUE) {
        $response = ["status" => "success", "id" => $conn->insert_id];
    } else {
        $response = ["status" => "error", "message" => $conn->error];
    }
} else {
    $response = ["status" => "error", "message" => "Address is required"];
}

$conn->close();
ob_end_clean();
header('Content-Type: application/json');
echo json_encode($response);
?>
