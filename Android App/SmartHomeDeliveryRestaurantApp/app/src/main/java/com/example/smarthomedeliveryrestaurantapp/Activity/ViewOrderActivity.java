package com.example.smarthomedeliveryrestaurantapp.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.smarthomedeliveryrestaurantapp.AdapterClass.ViewOderAdapter;
import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.HomePage;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.pojoClass.pojo_View_Order;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class ViewOrderActivity extends AppCompatActivity {

    List<pojo_View_Order> list;
    ViewOderAdapter adapter;
    ListView lv_view_order;
    TextView tv_no_record;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_order);

        setTitle("My Orders");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        list = new ArrayList<>();
        lv_view_order = findViewById(R.id.lv_view_order);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getViewOrder();
    }

    private void getViewOrder() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("restaurant_name",preferences.getString("restaurant_name",null));
        client.post(Config.url_view_restaurant_order,params,new JsonHttpResponseHandler() {
                    @Override
                    public void onStart() {
                        progress.setVisibility(View.VISIBLE);
                        super.onStart();
                    }

                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        progress.setVisibility(View.GONE);
                        try {
                            JSONArray jsonArray = response.getJSONArray("viewrestaurantorder");
                            for (int i=0;i<jsonArray.length();i++)
                            {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                String order_no=jsonObject.getString("id");
                                String username=jsonObject.getString("username");
                                String category_type=jsonObject.getString("category_type");
                                String food_name=jsonObject.getString("restaurant_dish_name");
                                String food_weight=jsonObject.getString("food_weight");
                                String food_price=jsonObject.getString("restaurant_dish_price");
                                String customer_name=jsonObject.getString("customer_name");
                                String customer_mobile_no=jsonObject.getString("customer_mobile_no");

                                list.add(new pojo_View_Order(order_no,username,category_type,food_name,food_weight,
                                        food_price,customer_name,customer_mobile_no));
                            }

                            adapter = new ViewOderAdapter(list,ViewOrderActivity.this,tv_no_record);
                            lv_view_order.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        Toast.makeText(ViewOrderActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
                    }
                }
        );

    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(ViewOrderActivity.this, HomePage.class));
        finish();
    }
}
