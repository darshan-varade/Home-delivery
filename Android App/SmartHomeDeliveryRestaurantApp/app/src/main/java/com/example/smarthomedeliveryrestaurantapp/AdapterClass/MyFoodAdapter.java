package com.example.smarthomedeliveryrestaurantapp.AdapterClass;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.example.smarthomedeliveryrestaurantapp.Activity.SingleItem;
import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.pojoClass.pojo_My_Food;
import com.squareup.picasso.Picasso;

import java.util.List;

public class MyFoodAdapter extends BaseAdapter {

    List<pojo_My_Food> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public MyFoodAdapter(List<pojo_My_Food> list, Activity activity, TextView tv_no_record) {
        this.list = list;
        this.activity = activity;
        this.tv_no_record = tv_no_record;

        preferences = PreferenceManager.getDefaultSharedPreferences(activity);
        editor = preferences.edit();
    }



    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View v, ViewGroup parent) {

        final MyFoodAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (v == null)
        {
            holder = new MyFoodAdapter.ViewHolder();
            v = inflater.inflate(R.layout.list_my_food,null);

            holder.cv_my_food = v.findViewById(R.id.cardview_my_food);
            holder.img_my_food_restaurant_image = v.findViewById(R.id.img_my_food_restaurant_image);
            holder.txt_my_food_restaurant_name = v.findViewById(R.id.txt_my_food_restaurant_name);
            holder.txt_my_food_restaurant_thali_name = v.findViewById(R.id.txt_my_food_restaurant_dish_name);
            holder.txt_my_food_restaurant_desc = v.findViewById(R.id.txt_my_food_restaurant_desc);
            holder.txt_my_food_restaurant_price = v.findViewById(R.id.txt_my_food_restaurant_price);
            holder.txt_my_food_restaurant_time_delivery = v.findViewById(R.id.txt_my_food_restaurant_time_delivery);
            holder.rating_my_food = v.findViewById(R.id.rating_my_food_restaurant);


            v.setTag(holder);
        }else
        {
            holder = (MyFoodAdapter.ViewHolder) v.getTag();
        }

        final pojo_My_Food obj = list.get(position);
        holder.txt_my_food_restaurant_name.setText(obj.getRestaurant_name());
        holder.txt_my_food_restaurant_thali_name.setText(obj.getRestaurant_thali_name());
        holder.txt_my_food_restaurant_desc.setText(obj.getRestaurant_desc());
        holder.txt_my_food_restaurant_price.setText("Price: \u20B9"+obj.getRestaurant_price());
        holder.txt_my_food_restaurant_time_delivery.setText("Minute For Delivery: "+obj.getRestaurant_time_delivery()+"Min");
        holder.rating_my_food.setRating(Float.parseFloat(obj.getRestaurant_rating()));

        Picasso.with(activity).load(Config.OnlineImageAddress+""+obj.getRestaurant_image()).placeholder(R.drawable.profileimage).error(R.drawable.image_not_load).into(holder.img_my_food_restaurant_image);

//        holder.cv_my_food.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(activity, SingleItem.class);
//                intent.putExtra("category_type",obj.getCategory_type());
//                intent.putExtra("restaurant_name",obj.getRestaurant_name());
//                intent.putExtra("restaurant_dish_image",obj.getRestaurant_image());
//                intent.putExtra("restaurant_dish_name",obj.getRestaurant_thali_name());
//                intent.putExtra("restaurant_dish_desc",obj.getRestaurant_desc());
//                intent.putExtra("restaurant_dish_price",obj.getRestaurant_price());
//                intent.putExtra("restaurant_dish_time_delivery",obj.getRestaurant_time_delivery());
//                intent.putExtra("restaurant_dish_rating",obj.getRestaurant_rating());
//                activity.startActivity(intent);
//                activity.finish();
//            }
//        });

        return v;
    }

    class ViewHolder
    {
        TextView txt_my_food_restaurant_name,txt_my_food_restaurant_thali_name,txt_my_food_restaurant_desc,txt_my_food_restaurant_price,txt_my_food_restaurant_time_delivery;
        ImageView img_my_food_restaurant_image;
        RatingBar rating_my_food;
        CardView cv_my_food;

    }
}
