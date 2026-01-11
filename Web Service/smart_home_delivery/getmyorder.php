<?php
require_once("database.php");
  mysqli_set_charset($con,"utf8");

$username = $_POST['username'];
$sql="SELECT id,username,category_type,restaurant_name,restaurant_dish_name FROM my_order where username='$username'";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'username'=>$row[1],'category_type'=>$row[2],'restaurant_name'=>$row[3],'restaurant_dish_name'=>$row[4]));
}
echo json_encode(array('getMyOrder'=>$result));


mysqli_close($con);


?>


]