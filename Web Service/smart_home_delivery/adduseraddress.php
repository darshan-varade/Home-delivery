<?php
require_once("database.php");
$username = $_POST['username'];
$order_restaurant_name = $_POST['order_restaurant_name'];
$address=$_POST['address'];
$latitude=$_POST['latitude'];
$longitude=$_POST['longitude'];

$sql="insert into users_address(username,order_restaurant_name,address,latitude,longitude) values ('$username','$order_restaurant_name','$address','$latitude','$longitude')";
$result=mysqli_query($con,$sql);
if($result>0)
{
$response['success']=1;
}
else
{
	$response['success']=0;
}
echo json_encode($response);

?>