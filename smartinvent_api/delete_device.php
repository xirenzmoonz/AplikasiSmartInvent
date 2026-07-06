<?php
include 'db_config.php';
header('Content-Type: application/json');

if(!empty($_GET['id'])) {
    $id = $_GET['id'];
    $sql = "DELETE FROM network_devices WHERE id=$id";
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
