package com.example.smarthomedeliveryrestaurantapp.Comman;

public class Config {

    private static String OnlineAddress = "http://192.168.1.3:80/smart_home_delivery/restaurantapp/";
    public static String OnlineImageAddress = "http://192.168.1.3:80/smart_home_delivery/restaurantapp/upload/";

    public static String url_addpurevegfoodimage=OnlineAddress+ "addpurevegrestaurantimage.php";
    public static String url_addnonvegfoodimage=OnlineAddress+ "addnonvegrestaurantimage.php";
    public static String url_addsouthindianfoodimage=OnlineAddress+ "addsouthindianrestaurantimage.php";
    public static String url_addfastfoodimage=OnlineAddress+ "addfastfoodrestaurantimage.php";

    public static String url_add_restaurant = OnlineAddress+ "register_restaurant.php";
    public static String url_addrestaurantimage=OnlineAddress+ "addrestaurantimage.php";
    public static String url_add_address = OnlineAddress + "addrestaurantaddress.php";
    public static String url_login = OnlineAddress+ "loginUser.php";

    public static String url_pure_veg_restaurant = OnlineAddress + "getpurevegrestaurant.php";
    public static String url_non_veg_restaurant = OnlineAddress + "getnonvegrestaurant.php";
    public static String url_south_indian_restaurant = OnlineAddress + "getsouthindianrestaurant.php";
    public static String url_fast_food_restaurant = OnlineAddress + "getfastfoodrestaurant.php";

    public static String url_addpurevegfood = OnlineAddress + "addpurevegfood.php";
    public static String url_addnonvegfood = OnlineAddress + "addnonvegfood.php";
    public static String url_addsouthindinafood = OnlineAddress + "addsouthindianfood.php";
    public static String url_addfastfood = OnlineAddress + "addfastfood.php";

    public static String url_view_restaurant_order = OnlineAddress + "viewrestaurantorder.php";
    public static String url_restaurant_profile = OnlineAddress + "getmyprofile.php";
    public static String url_my_address = OnlineAddress + "getrestaurantaddress.php";
    public static String url_customer_address = OnlineAddress + "getuserslocation.php";

}
