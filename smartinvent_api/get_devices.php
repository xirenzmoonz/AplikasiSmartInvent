<?php
include 'db_config.php';
$devices = array();
$result = $conn->query("SELECT * FROM network_devices");
if ($result) {
    while($row = $result->fetch_assoc()) {
        $row['id'] = (int)$row['id'];
        $devices[] = $row;
    }
}
header('Content-Type: application/json');
echo json_encode($devices);
$conn->close();
?>
