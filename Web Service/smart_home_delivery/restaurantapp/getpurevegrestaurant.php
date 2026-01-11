<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

$pure_veg_restaurant_name=$_POST['pure_veg_restaurant_name'];
$sql="SELECT id,category_type,pure_veg_restaurant_image,pure_veg_restaurant_name,pure_veg_restaurant_thali_name,pure_veg_restaurant_desc,pure_veg_restaurant_price,pure_veg_restaurant_time_delivery,pure_veg_restaurant_rating,food_weight FROM pure_veg_restaurant where pure_veg_restaurant_name='$pure_veg_restaurant_name'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type_veg'=>$row[1],'pure_veg_restaurant_image'=>$row[2],'pure_veg_restaurant_name'=>$row[3],'pure_veg_restaurant_thali_name'=>$row[4],'pure_veg_restaurant_desc'=>$row[5],'pure_veg_restaurant_price'=>$row[6],'pure_veg_restaurant_time_delivery'=>$row[7],'pure_veg_restaurant_rating'=>$row[8],'food_weight'=>$row[9]));
}
echo json_encode(array('getPureVegRestaurant'=>$result));

mysqli_close($con);
?>
