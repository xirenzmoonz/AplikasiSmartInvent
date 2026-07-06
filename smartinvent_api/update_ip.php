<?php
include 'db_config.php';
header('Content-Type: application/json');

$data = json_decode(file_get_contents('php://input'), true);
if(!empty($data['id'])) {
    $id = $conn->real_escape_string($data['id']);
    $address = $conn->real_escape_string($data['address']);
    $status = $conn->real_escape_string($data['status']);
    $desc = $conn->real_escape_string($data['description']);

    $sql = "UPDATE ip_addresses SET address='$address', status='$status', description='$desc' WHERE id=$id";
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
