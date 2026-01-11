<?php
require_once("database.php");
$username = $_POST['username'];
$category_type=$_POST['category_type'];
$restaurant_name=$_POST['restaurant_name'];
$restaurant_dish_name=$_POST['restaurant_dish_name'];
$food_weight=$_POST['food_weight'];
$restaurant_dish_desc=$_POST['restaurant_dish_desc'];
$restaurant_dish_price=$_POST['restaurant_dish_price'];
$restaurant_dish_time_delivery=$_POST['restaurant_dish_time_delivery'];
$restaurant_dish_rating=$_POST['restaurant_dish_rating'];

$sql="insert into my_order(username,category_type,restaurant_name,restaurant_dish_name,food_weight,restaurant_dish_desc,restaurant_dish_price,restaurant_dish_time_delivery,restaurant_dish_rating) values('$username','$category_type','$restaurant_name','$restaurant_dish_name','$food_weight','$restaurant_dish_desc','$restaurant_dish_price','$restaurant_dish_time_delivery','$restaurant_dish_rating')";
$result=mysqli_query($con,$sql);
if($result>0)
{
$response['success']=1;
$response['lastinsertedid'] = mysqli_insert_id($con);
}
else
{
	$response['success']=0;
}
echo json_encode($response);

?>