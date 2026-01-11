<?php
require_once("database.php");
$username = $_POST['username'];
$user_rating=$_POST['user_rating'];
$user_review=$_POST['user_review'];



$sql="insert into rating_review(username,user_rating,user_review) values('$username','$user_rating','$user_review')";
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