<?php
require_once("database.php");

$restaurant_name = $_POST['restaurant_name'];
$sql = "SELECT my_order.id,my_order.username,my_order.category_type,my_order.restaurant_name,my_order.restaurant_dish_name,my_order.food_weight,my_order.restaurant_dish_price,register_users.name,register_users.mobile_no from my_order INNER JOIN register_users ON my_order.username = register_users.username where my_order.restaurant_name = '$restaurant_name'";

$result = array();
$data = mysqli_query($con,$sql);
while ($row = mysqli_fetch_array($data)) {

	array_push($result,array('id'=>$row[0],'username'=>$row[1],'category_type'=>$row[2],'restaurant_name'=>$row[3],'restaurant_dish_name'=>$row[4],'food_weight'=>$row[5],'restaurant_dish_price'=>$row[6],'customer_name'=>$row[7],'customer_mobile_no'=>$row[8]));
 } 

echo json_encode(array('viewrestaurantorder'=>$result));
mysqli_close($con);
?>
