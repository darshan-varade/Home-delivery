<?php
require_once("database.php");

$username = $_POST['username'];
$sql="SELECT id,image,name,mobile_no,email,username FROM register_users where username='$username'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'image'=>$row[1],'name'=>$row[2],'mobile_no'=>$row[3],'email'=>$row[4],'username'=>$row[5]));
}
echo json_encode(array('getMyProfile'=>$result));


mysqli_close($con);


?>


]