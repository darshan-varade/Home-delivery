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

import com.niksample.smarthomedelivery.Activity.SingleItem;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_Single_Item_Suggestion_Item;
import com.squareup.picasso.Picasso;

import java.util.List;

public class SingleItemSuggestionItemAdapter extends BaseAdapter {

    List<pojo_Single_Item_Suggestion_Item> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public SingleItemSuggestionItemAdapter(List<pojo_Single_Item_Suggestion_Item> list, Activity activity, TextView tv_no_record) {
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

        final SingleItemSuggestionItemAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (v == null)
        {
            holder = new SingleItemSuggestionItemAdapter.ViewHolder();
            v = inflater.inflate(R.layout.list_single_page_dishes_suggestion,null);

            holder.cv_single_item_suggestion_item = v.findViewById(R.id.cardview_single_item_suggestion_item);
            holder.img_single_item_restaurant_image = v.findViewById(R.id.img_single_item_suggestion_item_image);
            holder.txt_single_item_restaurant_name = v.findViewById(R.id.txt_single_item_suggestion_item_name);
            holder.txt_single_item_restaurant_thali_name = v.findViewById(R.id.txt_single_item_suggestion_item_dish_name);
            holder.txt_single_item_restaurant_desc = v.findViewById(R.id.txt_single_item_suggestion_item_desc);
            holder.txt_single_item_restaurant_price = v.findViewById(R.id.txt_single_item_suggestion_item_price);
            holder.txt_single_item_restaurant_time_delivery = v.findViewById(R.id.txt_single_item_suggestion_item_time_delivery);
            holder.rating_single_item = v.findViewById(R.id.rating_single_item_suggestion_item_rating);

            v.setTag(holder);
        }else
        {
            holder = (SingleItemSuggestionItemAdapter.ViewHolder) v.getTag();
        }

        final pojo_Single_Item_Suggestion_Item obj = list.get(position);
        holder.txt_single_item_restaurant_name.setText(obj.getRestaurant_name());
        holder.txt_single_item_restaurant_thali_name.setText(obj.getRestaurant_thali_name());
        holder.txt_single_item_restaurant_desc.setText(obj.getRestaurant_desc());
        holder.txt_single_item_restaurant_price.setText("Price: \u20B9"+obj.getRestaurant_price());
        holder.txt_single_item_restaurant_time_delivery.setText("Time For Delivery: "+obj.getRestaurant_time_delivery()+"Min");
        holder.rating_single_item.setRating(Float.parseFloat(obj.getRestaurant_rating()));

        editor.putString("category_type",obj.getCategory_type());
        editor.putString("restaurant_name",holder.txt_single_item_restaurant_name.getText().toString()).commit();
        editor.putString("restaurant_dish_name",holder.txt_single_item_restaurant_thali_name.getText().toString()).commit();
        editor.putString("restaurant_dish_desc",holder.txt_single_item_restaurant_desc.getText().toString()).commit();
        editor.putString("restaurant_dish_price",holder.txt_single_item_restaurant_price.getText().toString()).commit();
        editor.putString("restaurant_dish_time_delivery",holder.txt_single_item_restaurant_price.getText().toString()).commit();
        editor.putString("restaurant_dish_rating",obj.getRestaurant_rating()).commit();

        Picasso.with(activity).load(Config.OnlineImageAddress+""+obj.getRestaurant_image()).fit().placeholder(R.drawable.profileimage)
                .error(R.drawable.image_not_load).into(holder.img_single_item_restaurant_image);

        holder.cv_single_item_suggestion_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity, SingleItem.class);
                intent.putExtra("category_type",obj.getCategory_type());
                intent.putExtra("restaurant_dish_image",obj.getRestaurant_image());
                intent.putExtra("restaurant_name",obj.getRestaurant_name());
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
        TextView txt_single_item_restaurant_name,txt_single_item_restaurant_thali_name,txt_single_item_restaurant_desc,txt_single_item_restaurant_price,txt_single_item_restaurant_time_delivery;
        ImageView img_single_item_restaurant_image;
        RatingBar rating_single_item;
        CardView cv_single_item_suggestion_item;

    }
}
