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
import android.widget.TextView;

import com.example.smarthomedeliveryrestaurantapp.Activity.CustomerAddressMapActivity;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.pojoClass.pojo_View_Order;

import java.util.List;

public class ViewOderAdapter extends BaseAdapter {

    List<pojo_View_Order> list;
    Activity activity;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public ViewOderAdapter(List<pojo_View_Order> list, Activity activity, TextView tv_no_record) {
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
    public View getView(int position, View view, ViewGroup parent) {
        final ViewOderAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null)
        {
            holder = new ViewOderAdapter.ViewHolder();
            view = inflater.inflate(R.layout.list_view_order,null);

            holder.txt_order_no = view.findViewById(R.id.txt_order_no);
            holder.txt_category_type = view.findViewById(R.id.txt_order_category_type);
            holder.txt_food_name = view.findViewById(R.id.txt_order_food_name);
            holder.txt_food_price = view.findViewById(R.id.txt_order_food_price);
            holder.txt_customer_name = view.findViewById(R.id.txt_order_customer_name);
            holder.txt_customer_mobile_no = view.findViewById(R.id.txt_order_mobile_no);
            holder.img_customer_address = view.findViewById(R.id.img_customer_address);
            holder.txt_customer_address = view.findViewById(R.id.txt_customer_address);
            holder.txt_food_delivery_type = view.findViewById(R.id.txt_order_delivery_type);

            view.setTag(holder);
        }
        else
        {
            holder = (ViewOderAdapter.ViewHolder) view.getTag();
        }

        final  pojo_View_Order obj = list.get(position);
        holder.txt_order_no.setText(obj.getOrder_no());
        holder.txt_category_type.setText(obj.getCategory_type());
        holder.txt_food_name.setText(obj.getFood_name());
        holder.txt_food_price.setText("Price \u20B9"+obj.getFood_price());
        holder.txt_customer_name.setText(obj.getCustomer_name());
        holder.txt_customer_mobile_no.setText(obj.getCustomer_mobile_no());
        holder.txt_food_delivery_type.setText(obj.getFood_weight());

        if (holder.txt_food_delivery_type.getText().toString().equals("1"))
        {
            holder.txt_food_delivery_type.setText("Drone Delivery");
        }
        else
        {
            holder.txt_food_delivery_type.setText("Normal Delivery");
        }

        holder.img_customer_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(new Intent(activity, CustomerAddressMapActivity.class));
                activity.finish();
            }
        });

        holder.txt_customer_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.startActivity(new Intent(activity, CustomerAddressMapActivity.class));
                activity.finish();
            }
        });

        return view;
    }

    class ViewHolder
    {
        TextView txt_order_no,txt_username,txt_category_type,txt_food_name,txt_food_delivery_type,txt_food_price,txt_customer_name,txt_customer_mobile_no;
        TextView txt_customer_address;
        ImageView img_customer_address;
    }
}
