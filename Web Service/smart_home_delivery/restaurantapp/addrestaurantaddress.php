<?php
require_once("database.php");
$username = $_POST['username'];
$address=$_POST['address'];
$latitude=$_POST['latitude'];
$longitude=$_POST['longitude'];

$sql="update register_restaurant set address='$address',latitude='$latitude',longitude = '$longitude' where username='$username'";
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