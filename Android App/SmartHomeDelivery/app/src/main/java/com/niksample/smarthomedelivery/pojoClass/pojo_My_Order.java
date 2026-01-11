package com.niksample.smarthomedelivery.pojoClass;

public class pojo_My_Order {

    String category_type,restaurant_name,restaurant_dish_name;

    public pojo_My_Order(String category_type, String restaurant_name, String restaurant_dish_name) {
        this.category_type = category_type;
        this.restaurant_name = restaurant_name;
        this.restaurant_dish_name = restaurant_dish_name;
    }
    public String getCategory_type() {
        return category_type;
    }

    public void setCategory_type(String category_type) {
        this.category_type = category_type;
    }

    public String getRestaurant_name() {
        return restaurant_name;
    }

    public void setRestaurant_name(String restaurant_name) {
        this.restaurant_name = restaurant_name;
    }

    public String getRestaurant_dish_name() {
        return restaurant_dish_name;
    }

    public void setRestaurant_dish_name(String restaurant_dish_name) {
        this.restaurant_dish_name = restaurant_dish_name;
    }
}
