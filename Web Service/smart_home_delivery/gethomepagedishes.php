<?php
require_once("database.php");
  
$sql="SELECT id,category_type,restaurant_image,restaurant_name,restaurant_desc,restaurant_rating FROM homepage_cardview_vertical";

$result=array();

$data=mysqli_query($con,$sql);

while($row=mysqli_fetch_array($data))
{
	array_push($result,array('id'=>$row[0],'category_type'=>$row[1],'restaurant_image'=>$row[2],'restaurant_name'=>$row[3],'restaurant_desc'=>$row[4],'restaurant_rating'=>$row[5]));
}
echo json_encode(array('gethomepagecardviewvertical'=>$result));


mysqli_close($con);


?>
