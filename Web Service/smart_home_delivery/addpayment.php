<?php
require_once("database.php");
$username = $_POST['username'];
$card_holder_name=$_POST['card_holder_name'];
$card_no=$_POST['card_no'];
$card_expiry_date=$_POST['card_expiry_date'];
$cvv_no=$_POST['cvv_no'];


$sql="insert into user_payment(username,card_holder_name,card_no,card_expiry_date,cvv_no) values('$username','$card_holder_name','$card_no','$card_expiry_date','$cvv_no')";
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