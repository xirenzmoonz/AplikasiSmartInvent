<?php
include 'db_config.php';
header('Content-Type: application/json');

$data = json_decode(file_get_contents('php://input'), true);
if(!empty($data['id'])) {
    $id = $conn->real_escape_string($data['id']);
    $name = $conn->real_escape_string($data['name']);
    $type = $conn->real_escape_string($data['type']);
    $location = $conn->real_escape_string($data['location']);
    $status = $conn->real_escape_string($data['status']);

    $sql = "UPDATE network_devices SET name='$name', type='$type', location='$location', status='$status' WHERE id=$id";
    if ($conn->query($sql) === TRUE) {
        echo json_encode(["status" => "success"]);
    } else {
        http_response_code(500);
        echo json_encode(["status" => "error", "message" => $conn->error]);
    }
} else {
    http_response_code(400);
    echo json_encode(["status" => "error", "message" => "ID is required"]);
}
$conn->close();
?>
