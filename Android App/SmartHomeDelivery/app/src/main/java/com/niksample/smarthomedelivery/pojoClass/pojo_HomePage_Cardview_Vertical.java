package com.niksample.smarthomedelivery.pojoClass;

public class pojo_HomePage_Cardview_Vertical {

    String txt_categort_type,txt_restaurant_name,txt_restaurant_desc,txt_restaurant_rating;

    public pojo_HomePage_Cardview_Vertical(String txt_categort_type, String txt_restaurant_name, String txt_restaurant_desc, String txt_restaurant_rating) {
        this.txt_categort_type = txt_categort_type;
//        this.txt_restaurant_image = txt_restaurant_image;
        this.txt_restaurant_name = txt_restaurant_name;
        this.txt_restaurant_desc = txt_restaurant_desc;
        this.txt_restaurant_rating = txt_restaurant_rating;
    }


    public String getTxt_categort_type() {
        return txt_categort_type;
    }

    public void setTxt_categort_type(String txt_categort_type) {
        this.txt_categort_type = txt_categort_type;
    }

//    public String getTxt_restaurant_image() {
//        return txt_restaurant_image;
//    }
//
//    public void setTxt_restaurant_image(String txt_restaurant_image) {
//        this.txt_restaurant_image = txt_restaurant_image;
//    }

    public String getTxt_restaurant_name() {
        return txt_restaurant_name;
    }

    public void setTxt_restaurant_name(String txt_restaurant_name) {
        this.txt_restaurant_name = txt_restaurant_name;
    }

    public String getTxt_restaurant_desc() {
        return txt_restaurant_desc;
    }

    public void setTxt_restaurant_desc(String txt_restaurant_desc) {
        this.txt_restaurant_desc = txt_restaurant_desc;
    }

    public float getTxt_restaurant_rating() {

        return Float.parseFloat(txt_restaurant_rating);
    }

    public void setTxt_restaurant_rating(String txt_restaurant_rating) {
        this.txt_restaurant_rating = txt_restaurant_rating;
    }
}
