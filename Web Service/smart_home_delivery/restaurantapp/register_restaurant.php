<?php
require_once("database.php");
$category_type=$_POST['category_type'];
$restaurant_name=$_POST['restaurant_name'];
$mobile_no=$_POST['mobile_no'];
$email=$_POST['email'];
$username=$_POST['username'];
$password=$_POST['password'];


$sql="insert into register_restaurant(category_type,restaurant_name,mobile_no,email,username,password) values('$category_type','$restaurant_name','$mobile_no','$email','$username','$password')";
$result=mysqli_query($con,$sql);
if($result>0)
{
$response['success']=1;
$response['lastinsertedid']= mysqli_insert_id($con);
}

else
{
	$response['success']=0;
}
echo json_encode($response);

?>