<?php
require_once("database.php");

$username = $_POST['username'];
$sql = "SELECT register_restaurant.username,register_restaurant.restaurant_name,register_restaurant.address,register_restaurant.latitude,register_restaurant.longitude,users_address.address,users_address.latitude,users_address.longitude from register_restaurant INNER JOIN users_address ON register_restaurant.restaurant_name = users_address.order_restaurant_name where register_restaurant.username = '$username'";

$result = array();
$data = mysqli_query($con,$sql);
while ($row = mysqli_fetch_array($data)) {

	array_push($result,array('username'=>$row[0],'restaurant_name'=>$row[1],'restaurant_address'=>$row[2],'restaurant_latitude'=>$row[3],'restaurant_longitude'=>$row[4],'users_address'=>$row[5],'users_latitude'=>$row[6],'users_longitude'=>$row[7]));
 } 

echo json_encode(array('getuserslocation'=>$result));
mysqli_close($con);
?>
