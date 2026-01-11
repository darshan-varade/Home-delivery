<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

$south_indian_restaurant_name = $_POST['south_indian_restaurant_name'];
$sql="SELECT id,category_type,south_indian_restaurant_image,south_indian_restaurant_name,south_indian_restaurant_thali_name,south_indian_restaurant_desc,south_indian_restaurant_price,south_indian_restaurant_time_delivery,south_indian_restaurant_rating,food_weight FROM south_indian_restaurant where south_indian_restaurant_name='$south_indian_restaurant_name'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type_south_indian'=>$row[1],'south_indian_restaurant_image'=>$row[2],'south_indian_restaurant_name'=>$row[3],'south_indian_restaurant_thali_name'=>$row[4],'south_indian_restaurant_desc'=>$row[5],'south_indian_restaurant_price'=>$row[6],'south_indian_restaurant_time_delivery'=>$row[7],'south_indian_restaurant_rating'=>$row[8],'food_weight'=>$row[9]));
}
echo json_encode(array('getSouthIndianRestaurant'=>$result));


mysqli_close($con);


?>


]