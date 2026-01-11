<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

// $election_state = $_POST['election_state'];
$sql="SELECT id,category_type,fast_food_restaurant_image,fast_food_restaurant_name,fast_food_restaurant_thali_name,food_weight,fast_food_restaurant_desc,fast_food_restaurant_price,fast_food_restaurant_time_delivery,fast_food_restaurant_rating FROM fast_food_restaurant";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type_fast_food'=>$row[1],'fast_food_restaurant_image'=>$row[2],'fast_food_restaurant_name'=>$row[3],'fast_food_restaurant_thali_name'=>$row[4],'food_weight'=>$row[5],'fast_food_restaurant_desc'=>$row[6],'fast_food_restaurant_price'=>$row[7],'fast_food_restaurant_time_delivery'=>$row[8],'fast_food_restaurant_rating'=>$row[9]));
}
echo json_encode(array('getFastFoodRestaurant'=>$result));


mysqli_close($con);


?>


]