package com.niksample.smarthomedelivery.pojoClass;

public class pojo_South_Indian {

    String category_type,restaurant_image,restaurant_name,restaurant_thali_name,food_weight,
            restaurant_desc,restaurant_price,restaurant_time_delivery,restaurant_rating;

    public pojo_South_Indian(String category_type, String restaurant_image,String restaurant_name, String restaurant_thali_name,String food_weight,
                             String restaurant_desc, String restaurant_price, String restaurant_time_delivery, String restaurant_rating) {
        this.category_type = category_type;
        this.restaurant_image = restaurant_image;
        this.restaurant_name = restaurant_name;
        this.restaurant_thali_name = restaurant_thali_name;
        this.food_weight = food_weight;
        this.restaurant_desc = restaurant_desc;
        this.restaurant_price = restaurant_price;
        this.restaurant_time_delivery = restaurant_time_delivery;
        this.restaurant_rating = restaurant_rating;
    }

    public String getCategory_type() {
        return category_type;
    }

    public void setCategory_type(String category_type) {
        this.category_type = category_type;
    }

    public String getRestaurant_image() {
        return restaurant_image;
    }

    public void setRestaurant_image(String restaurant_image) {
        this.restaurant_image = restaurant_image;
    }

    public String getRestaurant_name() {
        return restaurant_name;
    }

    public void setRestaurant_name(String restaurant_name) {
        this.restaurant_name = restaurant_name;
    }

    public String getRestaurant_thali_name() {
        return restaurant_thali_name;
    }

    public void setRestaurant_thali_name(String restaurant_thali_name) {
        this.restaurant_thali_name = restaurant_thali_name;
    }

    public String getFood_weight() {
        return food_weight;
    }

    public void setFood_weight(String food_weight) {
        this.food_weight = food_weight;
    }

    public String getRestaurant_desc() {
        return restaurant_desc;
    }

    public void setRestaurant_desc(String restaurant_desc) {
        this.restaurant_desc = restaurant_desc;
    }

    public String getRestaurant_price() {
        return restaurant_price;
    }

    public void setRestaurant_price(String restaurant_price) {
        this.restaurant_price = restaurant_price;
    }

    public String getRestaurant_time_delivery() {
        return restaurant_time_delivery;
    }

    public void setRestaurant_time_delivery(String restaurant_time_delivery) {
        this.restaurant_time_delivery = restaurant_time_delivery;
    }

    public String getRestaurant_rating() {
        return restaurant_rating;
    }

    public void setRestaurant_rating(String restaurant_rating) {
        this.restaurant_rating = restaurant_rating;
    }
}
