<?php
require_once("database.php");

$sql = "SELECT my_order.id,my_order.username,my_order.category_type,my_order.restaurant_name,my_order.restaurant_dish_name,my_order.restaurant_dish_price,register_users.name,register_users.mobile_no,users_address.address from ((my_order INNER JOIN register_users ON my_order.username = register_users.username) INNER JOIN users_address ON my_order.username = users_address.username)";

$result=array();
$data=mysqli_query($con,$sql);

while ($row=mysqli_fetch_array($data)) {
	array_push($result,array('id'=>$row[0],'username'=>$row[1],'category_type'=>$row[2],'restaurant_name'=>$row[3],'restaurant_dish_name'=>$row[4],'restaurant_dish_price'=>$row[5],'name'=>$row[6],'mobile_no'=>$row[7],'address'=>$row[8]));
}

echo json_encode(array('vieworder'=>$result));
mysqli_close($con);

?>