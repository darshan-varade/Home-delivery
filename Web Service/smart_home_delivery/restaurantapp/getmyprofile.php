<?php
require_once("database.php");

$username = $_POST['username'];
$sql="SELECT id,category_type,restaurant_name,restaurant_image,mobile_no,email,username FROM register_restaurant where username='$username'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type'=>$row[1],'restaurant_name'=>$row[2],'restaurant_image'=>$row[3],'mobile_no'=>$row[4],'email'=>$row[5],'username'=>$row[6]));
}
echo json_encode(array('getMyProfile'=>$result));

mysqli_close($con);

?>