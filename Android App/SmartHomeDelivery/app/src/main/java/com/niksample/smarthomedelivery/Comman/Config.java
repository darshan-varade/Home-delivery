package com.niksample.smarthomedelivery.Comman;

public class Config {

    private static String OnlineAddress = "http://192.168.1.3:80/smart_home_delivery/";
    public static String OnlineImageAddress = "http://192.168.1.3:80/smart_home_delivery/restaurantapp/upload/";

    public static String url_addusers = OnlineAddress+ "registerUser.php";
    public static String url_login = OnlineAddress+ "loginUser.php";
    public static String url_HomePage_Cardview_Vertical = OnlineAddress + "gethomepagedishes.php";
    public static String url_pure_veg_restaurant = OnlineAddress + "getpurevegrestaurant.php";
    public static String url_non_veg_restaurant = OnlineAddress + "getnonvegrestaurant.php";
    public static String url_south_indian_restaurant = OnlineAddress + "getsouthindianrestaurant.php";
    public static String url_fast_food_restaurant = OnlineAddress + "getfastfoodrestaurant.php";
    public static String url_review_feedback = OnlineAddress + "addreviewandfeedback.php";
    public static String url_add_payment = OnlineAddress + "addpayment.php";

    public static String url_get_my_profile = OnlineAddress + "getmyprofile.php";
    public static String url_add_address = OnlineAddress + "adduseraddress.php";
    public static String url_get_user_address = OnlineAddress + "getuseraddress.php";

    public static String url_get_my_order = OnlineAddress + "getmyorder.php";
    public static String url_add_my_order = OnlineAddress + "addmyorder.php";
    public static String url_addorderfoodimage = OnlineAddress + "addmyorderimage.php";
}
