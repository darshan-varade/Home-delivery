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

import androidx.cardview.widget.CardView;

import com.niksample.smarthomedelivery.Activity.SingleItem;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_My_Order;
import com.niksample.smarthomedelivery.pojoClass.pojo_Non_Veg;
import com.squareup.picasso.Picasso;

import java.util.List;

public class MyOrderAdapter extends BaseAdapter {

    List<pojo_My_Order> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public MyOrderAdapter(List<pojo_My_Order> list, Activity activity, TextView tv_no_record) {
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

        final MyOrderAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (v == null)
        {
            holder = new MyOrderAdapter.ViewHolder();
            v = inflater.inflate(R.layout.list_my_order,null);

            holder.txt_category_type = v.findViewById(R.id.txt_my_order_category_type);
            holder.txt_restaurant_name = v.findViewById(R.id.txt_my_order_restaurant_name);
            holder.txt_restaurant_dish_name = v.findViewById(R.id.txt_my_order_restaurnat_dish_name);

            v.setTag(holder);
        }else
        {
            holder = (MyOrderAdapter.ViewHolder) v.getTag();
        }

        final pojo_My_Order obj = list.get(position);
        holder.txt_category_type.setText(obj.getCategory_type());
        holder.txt_restaurant_name.setText(obj.getRestaurant_name());
        holder.txt_restaurant_dish_name.setText(obj.getRestaurant_dish_name());

        return v;
    }

    class ViewHolder
    {
        TextView txt_category_type,txt_restaurant_name,txt_restaurant_dish_name;
    }


}
