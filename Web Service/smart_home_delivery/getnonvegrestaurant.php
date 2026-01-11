<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

// $election_state = $_POST['election_state'];
$sql="SELECT id,category_type,non_veg_restaurant_image,non_veg_restaurant_name,non_veg_restaurant_thali_name,food_weight,non_veg_restaurant_desc,non_veg_restaurant_price,non_veg_restaurant_time_delivery,non_veg_restaurant_rating FROM non_veg_restaurant";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type_non_veg'=>$row[1],'non_veg_restaurant_image'=>$row[2],'non_veg_restaurant_name'=>$row[3],'non_veg_restaurant_thali_name'=>$row[4],'food_weight'=>$row[5],'non_veg_restaurant_desc'=>$row[6],'non_veg_restaurant_price'=>$row[7],'non_veg_restaurant_time_delivery'=>$row[8],'non_veg_restaurant_rating'=>$row[9]));
}
echo json_encode(array('getNonVegRestaurant'=>$result));


mysqli_close($con);


?>


]