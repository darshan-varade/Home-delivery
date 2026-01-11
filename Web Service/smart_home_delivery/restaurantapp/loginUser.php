<?php
require_once("database.php");
$username=$_POST['username'];
$password=$_POST['password'];
$sql="select id,category_type,restaurant_name,username,password from register_restaurant where username='$username' and password='$password'";
$result=mysqli_query($con,$sql);
if($row=mysqli_fetch_array($result))
{
	$response["success"]=1;
	$response["id"]=$row['id'];
	$response["category_type"]=$row['category_type'];
	$response["restaurant_name"]=$row['restaurant_name'];
}
else
{
	$response["success"]=0;
}
echo json_encode($response);

?>