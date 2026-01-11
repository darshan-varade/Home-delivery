package com.niksample.smarthomedelivery.AdapterClass;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.niksample.smarthomedelivery.Activity.Pure_Veg_Restaurant_Screen;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_HomePage_Cardview_Vertical;

import java.util.List;

public class HomePageCardviewVerticalAdapter extends BaseAdapter {

    List<pojo_HomePage_Cardview_Vertical> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public HomePageCardviewVerticalAdapter(List<pojo_HomePage_Cardview_Vertical> list, Activity activity, TextView tv_no_record) {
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

        final HomePageCardviewVerticalAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (v == null)
        {
            holder = new HomePageCardviewVerticalAdapter.ViewHolder();
            v = inflater.inflate(R.layout.list_homage_cardview_vertical,null);

            holder.txt_category_type = v.findViewById(R.id.txt_homepage_cardview_vertical_category_type);
            holder.txt_restaurant_name = v.findViewById(R.id.txt_homepage_cardview_vertical_restaurant_name);
            holder.txt_restaurant_desc = v.findViewById(R.id.txt_homepage_cardview_vertical_restaurant_desc);
            holder.img_restaurant_image = v.findViewById(R.id.img_homepage_cardview_vertical_restaurant_image);
            holder.btn_view_all = v.findViewById(R.id.btn_view_all);
            holder.rating_restaurant_rating = v.findViewById(R.id.rating_homepage_cardview_vertical_restaurant_rating);

            v.setTag(holder);
        }else
        {
            holder = (HomePageCardviewVerticalAdapter.ViewHolder) v.getTag();
        }

        final pojo_HomePage_Cardview_Vertical obj = list.get(position);
        holder.txt_category_type.setText(obj.getTxt_categort_type());
        holder.txt_restaurant_name.setText(obj.getTxt_restaurant_name());
        holder.txt_restaurant_desc.setText(obj.getTxt_restaurant_desc());
        holder.rating_restaurant_rating.setRating(obj.getTxt_restaurant_rating());

        holder.btn_view_all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(activity, Pure_Veg_Restaurant_Screen.class);
                activity.startActivity(intent);
            }
        });

        return v;
    }

    class ViewHolder
    {
        TextView txt_category_type,txt_restaurant_name,txt_restaurant_desc;
        RatingBar rating_restaurant_rating;
        ImageView img_restaurant_image;
        CardView cv_homepage_cardview_vertical;
        Button btn_view_all;
    }
}
