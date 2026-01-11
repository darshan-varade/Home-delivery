<?php
require_once("database.php");
$category_type = $_POST['category_type'];
$restaurant_name=$_POST['restaurant_name'];
$food_name=$_POST['food_name'];
$food_weight=$_POST['food_weight'];
$food_description=$_POST['food_description'];
$food_price=$_POST['food_price'];
$food_time_delivery=$_POST['food_time_delivery'];
$food_rating=$_POST['food_rating'];


$sql="insert into non_veg_restaurant(category_type,non_veg_restaurant_name,non_veg_restaurant_thali_name,food_weight,non_veg_restaurant_desc,non_veg_restaurant_price,non_veg_restaurant_time_delivery,non_veg_restaurant_rating) values('$category_type','$restaurant_name','$food_name','$food_weight,','$food_description','$food_price','$food_time_delivery','$food_rating')";
$result=mysqli_query($con,$sql);
if($result>0)
{
$response['success']=1;
$response['lastinsertedid']=mysqli_insert_id($con);
}
else
{
	$response['success']=0;
}
echo json_encode($response);

?>