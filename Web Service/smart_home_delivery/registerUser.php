<?php
require_once("database.php");
$name=$_POST['name'];
$mobile_no=$_POST['mobile_no'];
$email=$_POST['email'];
$username=$_POST['username'];
$password=$_POST['password'];


$sql="insert into register_users(name,mobile_no,email,username,password) values('$name','$mobile_no','$email','$username','$password')";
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