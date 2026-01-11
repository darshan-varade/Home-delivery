package com.niksample.smarthomedelivery.Activity;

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

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.AdapterClass.MyOrderAdapter;
import com.niksample.smarthomedelivery.AdapterClass.NonVegAdapter;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_My_Order;
import com.niksample.smarthomedelivery.pojoClass.pojo_Non_Veg;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class MyOrderActivity extends AppCompatActivity {

    List<pojo_My_Order> list;
    MyOrderAdapter adapter;
    TextView tv_no_record;
    ListView lv_my_order;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        setTitle("My Order");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        list = new ArrayList<>();
        lv_my_order = findViewById(R.id.lv_my_order);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getMyOrder();
    }

    private void getMyOrder() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        client.post(Config.url_get_my_order, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                progress.setVisibility(View.GONE);
                try {
                    JSONArray jsonArray = response.getJSONArray("getMyOrder");
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String category_type = jsonObject.getString("category_type");
                        String restaurant_name = jsonObject.getString("restaurant_name");
                        String restaurant_dish_name = jsonObject.getString("restaurant_dish_name");


                        list.add(new pojo_My_Order(category_type,restaurant_name,restaurant_dish_name));
                    }

                    adapter = new MyOrderAdapter(list,MyOrderActivity.this,tv_no_record);
                    lv_my_order.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(MyOrderActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(MyOrderActivity.this,HomePage.class));
        finish();
    }
}
