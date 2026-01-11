<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

$category_type=$_POST['category_type'];
if ($category_type=="PURE VEGETARIAN") {

$sql="SELECT id,category_type,pure_veg_restaurant_image,pure_veg_restaurant_name,pure_veg_restaurant_thali_name,pure_veg_restaurant_desc,pure_veg_restaurant_price,pure_veg_restaurant_time_delivery,pure_veg_restaurant_rating FROM pure_veg_restaurant where pure_veg_restaurant_name='$pure_veg_restaurant_name'";

}
elseif ($category_type=="NON VEGETERIAN") {
$sql="SELECT id,category_type,non_veg_restaurant_image,non_veg_restaurant_name,non_veg_restaurant_thali_name,non_veg_restaurant_desc,non_veg_restaurant_price,non_veg_restaurant_time_delivery,non_veg_restaurant_rating FROM non_veg_restaurant where non_veg_restaurant_name='$non_veg_restaurant_name'";
}

if ($category_type=="SOUTH INDIAN") {

$sql="SELECT id,category_type,south_indian_restaurant_image,south_indian_restaurant_name,south_indian_restaurant_thali_name,south_indian_restaurant_desc,south_indian_restaurant_price,south_indian_restaurant_time_delivery,south_indian_restaurant_rating FROM south_indian_restaurant where south_indian_restaurant_name='$south_indian_restaurant_name'";

}
elseif ($category_type=="FAST FOOD") {
$sql="SELECT id,category_type,fast_food_restaurant_image,fast_food_restaurant_name,fast_food_restaurant_thali_name,fast_food_restaurant_desc,fast_food_restaurant_price,fast_food_restaurant_time_delivery,fast_food_restaurant_rating FROM fast_food_restaurant where fast_food_restaurant_name='$fast_food_restaurant_name'";
}

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type_fast_food'=>$row[1],'fast_food_restaurant_image'=>$row[2],'fast_food_restaurant_name'=>$row[3],'fast_food_restaurant_thali_name'=>$row[4],'fast_food_restaurant_desc'=>$row[5],'fast_food_restaurant_price'=>$row[6],'fast_food_restaurant_time_delivery'=>$row[7],'fast_food_restaurant_rating'=>$row[8]));
}
echo json_encode(array('getMyFoodRestaurant'=>$result));


mysqli_close($con);


?>


]