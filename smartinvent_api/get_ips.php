<?php
include 'db_config.php';
$ips = array();
$result = $conn->query("SELECT * FROM ip_addresses");
if ($result) {
    while($row = $result->fetch_assoc()) {
        $row['id'] = (int)$row['id'];
        if(isset($row['deviceId'])) $row['deviceId'] = (int)$row['deviceId'];
        $ips[] = $row;
    }
}
header('Content-Type: application/json');
echo json_encode($ips);
$conn->close();
?>
