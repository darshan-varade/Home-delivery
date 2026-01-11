package com.niksample.smarthomedelivery.AdapterClass;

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
import android.widget.Toast;

import androidx.cardview.widget.CardView;

import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.Activity.SingleItem;
import com.niksample.smarthomedelivery.pojoClass.pojo_Fast_Food;
import com.squareup.picasso.Picasso;

import java.util.List;

public class FastFoodAdapter extends BaseAdapter {

    List<pojo_Fast_Food> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public FastFoodAdapter(List<pojo_Fast_Food> list, Activity activity, TextView tv_no_record) {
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

        final FastFoodAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (v == null)
        {
            holder = new FastFoodAdapter.ViewHolder();
            v = inflater.inflate(R.layout.list_fast_food,null);

            holder.cv_fast_food = v.findViewById(R.id.cardview_fast_food);
            holder.img_fast_food = v.findViewById(R.id.img_fast_food_restaurant);
            holder.txt_fast_food_restaurant_name = v.findViewById(R.id.txt_fast_food_restaurant_name);
            holder.txt_fast_food_restaurant_thali_name = v.findViewById(R.id.txt_fast_food_restaurant_thali_name);
            holder.txt_fast_food_restaurant_desc = v.findViewById(R.id.txt_fast_food_restaurant_desc);
            holder.txt_fast_food_restaurant_price = v.findViewById(R.id.txt_fast_food_restaurant_price);
            holder.txt_fast_food_restaurant_time_delivery = v.findViewById(R.id.txt_fast_food_restaurant_time_delivery);
            holder.rating_fast_food = v.findViewById(R.id.rating_fast_food_restaurant);

            v.setTag(holder);
        }else
        {
            holder = (FastFoodAdapter.ViewHolder) v.getTag();
        }

        final pojo_Fast_Food obj = list.get(position);
        holder.txt_fast_food_restaurant_name.setText(obj.getRestaurant_name());
        holder.txt_fast_food_restaurant_thali_name.setText(obj.getRestaurant_thali_name());
        holder.txt_fast_food_restaurant_desc.setText(obj.getRestaurant_desc());
        holder.txt_fast_food_restaurant_price.setText("Price: \u20B9"+obj.getRestaurant_price());
        holder.txt_fast_food_restaurant_time_delivery.setText("Time for Delivery: "+obj.getRestaurant_time_delivery()+"Min");
        holder.rating_fast_food.setRating(Float.parseFloat(obj.getRestaurant_rating()));

        Picasso.with(activity).load(Config.OnlineImageAddress+""+obj.getRestaurant_image()).placeholder(R.drawable.profileimage).error(R.drawable.image_not_load).into(holder.img_fast_food);

        holder.cv_fast_food.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity,SingleItem.class);
                intent.putExtra("category_type",obj.getCategory_type());
                editor.putString("restaurant_name",obj.getRestaurant_name());
                intent.putExtra("restaurant_name",obj.getRestaurant_name());
                intent.putExtra("restaurant_dish_image",obj.getRestaurant_image());
                intent.putExtra("restaurant_dish_name",obj.getRestaurant_thali_name());
                intent.putExtra("food_weight",obj.getFood_weight());
                intent.putExtra("restaurant_dish_desc",obj.getRestaurant_desc());
                intent.putExtra("restaurant_dish_price",obj.getRestaurant_price());
                intent.putExtra("restaurant_dish_time_delivery",obj.getRestaurant_time_delivery());
                intent.putExtra("restaurant_dish_rating",obj.getRestaurant_rating());
                activity.startActivity(intent);
                activity.finish();
            }
        });

        return v;
    }

    class ViewHolder
    {
        TextView txt_fast_food_restaurant_name,txt_fast_food_restaurant_thali_name,txt_fast_food_restaurant_desc,txt_fast_food_restaurant_price,txt_fast_food_restaurant_time_delivery;
        ImageView img_fast_food;
        RatingBar rating_fast_food;
        CardView cv_fast_food;
    }

}
