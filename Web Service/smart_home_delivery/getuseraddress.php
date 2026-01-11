<?php
require_once("database.php");

$username = $_POST['username'];
$sql="SELECT id,username,address FROM users_address where username='$username'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'username'=>$row[1],'address'=>$row[2]));
}
echo json_encode(array('getUserAddress'=>$result));


mysqli_close($con);


?>


]