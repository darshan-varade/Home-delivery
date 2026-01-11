package com.example.smarthomedeliveryrestaurantapp.pojoClass;

public class pojo_View_Order {

    String order_no,username,category_type,food_name,food_weight,food_price,customer_name,customer_mobile_no;


    public pojo_View_Order(String order_no,String username, String category_type,String food_name,String food_weight, String food_price, String customer_name, String customer_mobile_no) {
        this.order_no = order_no;
        this.username = username;
        this.category_type = category_type;
        this.food_name = food_name;
        this.food_weight = food_weight;
        this.food_price = food_price;
        this.customer_name = customer_name;
        this.customer_mobile_no = customer_mobile_no;

    }

    public String getOrder_no() {
        return order_no;
    }

    public void setOrder_no(String order_no) {
        this.order_no = order_no;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getCategory_type() {
        return category_type;
    }

    public void setCategory_type(String category_type) {
        this.category_type = category_type;
    }

    public String getFood_name() {
        return food_name;
    }

    public void setFood_name(String food_name) {
        this.food_name = food_name;
    }

    public String getFood_weight() {
        return food_weight;
    }

    public void setFood_weight(String food_weight) {
        this.food_weight = food_weight;
    }

    public String getFood_price() {
        return food_price;
    }

    public void setFood_price(String food_price) {
        this.food_price = food_price;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getCustomer_mobile_no() {
        return customer_mobile_no;
    }

    public void setCustomer_mobile_no(String customer_mobile_no) {
        this.customer_mobile_no = customer_mobile_no;
    }

}
