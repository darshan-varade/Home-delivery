package com.example.smarthomedeliveryrestaurantapp.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.smarthomedeliveryrestaurantapp.AdapterClass.MyFoodAdapter;
import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.HomePage;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.pojoClass.pojo_My_Food;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class MyFoodActivity extends AppCompatActivity {

    List<pojo_My_Food> list;
    MyFoodAdapter adapter;
    TextView tv_no_record;
    ListView lv_my_food;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    String category_type;
    String restaurant_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_food);

        setTitle("My Food");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        //Remove the action bar and set image below the status bar
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);


        list = new ArrayList<>();
        lv_my_food = findViewById(R.id.lv_my_food);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        category_type = preferences.getString("category_type","");
        Toast.makeText(this, ""+category_type, Toast.LENGTH_SHORT).show();
        restaurant_name = preferences.getString("restaurant_name",null);

        if (category_type.equals("PURE VEGETARIAN"))
        {
            getPureVeg();
        }
        else if (category_type.equals("NON VEGETARIAN"))
        {
            getNonVeg();
        }
        else if (category_type.equals("SOUTH INDIAN"))
        {
            getSouthIndian();
        }
        else if (category_type.equals("FAST FOOD"))
        {
            getFastFood();
        }
    }


    private void getPureVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("pure_veg_restaurant_name",restaurant_name);
        client.post(Config.url_pure_veg_restaurant, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                progress.setVisibility(View.GONE);
                try {
                    JSONArray jsonArray = response.getJSONArray("getPureVegRestaurant");
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String category_type_veg = jsonObject.getString("category_type_veg");
                        String pure_veg_restaurant_image = jsonObject.getString("pure_veg_restaurant_image");
                        String pure_veg_restaurant_name = jsonObject.getString("pure_veg_restaurant_name");
                        String pure_veg_restaurant_thali_name = jsonObject.getString("pure_veg_restaurant_thali_name");
                        String pure_veg_restaurant_desc = jsonObject.getString("pure_veg_restaurant_desc");
                        String pure_veg_restaurant_price = jsonObject.getString("pure_veg_restaurant_price");
                        String pure_veg_restaurant_time_delivery = jsonObject.getString("pure_veg_restaurant_time_delivery");
                        String pure_veg_restaurant_rating = jsonObject.getString("pure_veg_restaurant_rating");

                        list.add(new pojo_My_Food(category_type_veg,pure_veg_restaurant_image,pure_veg_restaurant_name,pure_veg_restaurant_thali_name,pure_veg_restaurant_desc,pure_veg_restaurant_price,pure_veg_restaurant_time_delivery,pure_veg_restaurant_rating));
                    }

                    adapter = new MyFoodAdapter(list,MyFoodActivity.this,tv_no_record);
                    lv_my_food.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(MyFoodActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getNonVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("non_veg_restaurant_name",restaurant_name);
        client.post(Config.url_non_veg_restaurant, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                progress.setVisibility(View.GONE);
                try {
                    JSONArray jsonArray = response.getJSONArray("getNonVegRestaurant");
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String category_type_non_veg = jsonObject.getString("category_type_non_veg");
                        String non_veg_restaurant_image = jsonObject.getString("non_veg_restaurant_image");
                        String non_veg_restaurant_name = jsonObject.getString("non_veg_restaurant_name");
                        String non_veg_restaurant_thali_name = jsonObject.getString("non_veg_restaurant_thali_name");
                        String non_veg_restaurant_desc = jsonObject.getString("non_veg_restaurant_desc");
                        String non_veg_restaurant_price = jsonObject.getString("non_veg_restaurant_price");
                        String non_veg_restaurant_time_delivery = jsonObject.getString("non_veg_restaurant_time_delivery");
                        String non_veg_restaurant_rating = jsonObject.getString("non_veg_restaurant_rating");

                        list.add(new pojo_My_Food(category_type_non_veg,non_veg_restaurant_image,non_veg_restaurant_name,non_veg_restaurant_thali_name,non_veg_restaurant_desc,non_veg_restaurant_price,non_veg_restaurant_time_delivery,non_veg_restaurant_rating));
                    }

                    adapter = new MyFoodAdapter(list,MyFoodActivity.this,tv_no_record);
                    lv_my_food.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(MyFoodActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getSouthIndian() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("south_indian_restaurant_name",restaurant_name);
        client.post(Config.url_south_indian_restaurant, params, new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                progress.setVisibility(View.GONE);
                try {
                    JSONArray jsonArray = response.getJSONArray("getSouthIndianRestaurant");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String category_type_south_indian = jsonObject.getString("category_type_south_indian");
                        String south_indian_restaurant_image = jsonObject.getString("south_indian_restaurant_image");
                        String south_indian_restaurant_name = jsonObject.getString("south_indian_restaurant_name");
                        String south_indian_restaurant_thali_name = jsonObject.getString("south_indian_restaurant_thali_name");
                        String south_indian_restaurant_desc = jsonObject.getString("south_indian_restaurant_desc");
                        String south_indian_restaurant_price = jsonObject.getString("south_indian_restaurant_price");
                        String south_indian_restaurant_time_delivery = jsonObject.getString("south_indian_restaurant_time_delivery");
                        String south_indian_restaurant_rating = jsonObject.getString("south_indian_restaurant_rating");

                        list.add(new pojo_My_Food(category_type_south_indian, south_indian_restaurant_image, south_indian_restaurant_name, south_indian_restaurant_thali_name, south_indian_restaurant_desc, south_indian_restaurant_price, south_indian_restaurant_time_delivery, south_indian_restaurant_rating));
                    }

                    adapter = new MyFoodAdapter(list, MyFoodActivity.this, tv_no_record);
                    lv_my_food.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(MyFoodActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

        private void getFastFood() {

            AsyncHttpClient client = new AsyncHttpClient();
            RequestParams params = new RequestParams();

            params.put("fast_food_restaurant_name",restaurant_name);
            client.post(Config.url_fast_food_restaurant, params,new JsonHttpResponseHandler() {

                @Override
                public void onStart() {
                    progress.setVisibility(View.VISIBLE);
                    super.onStart();
                }

                @Override
                public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                    progress.setVisibility(View.GONE);
                    try {
                        JSONArray jsonArray = response.getJSONArray("getFastFoodRestaurant");
                        for (int i= 0 ; i<jsonArray.length(); i++)
                        {
                            JSONObject jsonObject = jsonArray.getJSONObject(i);
                            String category_type_fast_food = jsonObject.getString("category_type_fast_food");
                            String fast_food_restaurant_image = jsonObject.getString("fast_food_restaurant_image");
                            String fast_food_restaurant_name = jsonObject.getString("fast_food_restaurant_name");
                            String fast_food_restaurant_thali_name = jsonObject.getString("fast_food_restaurant_thali_name");
                            String fast_food_restaurant_desc = jsonObject.getString("fast_food_restaurant_desc");
                            String fast_food_restaurant_price = jsonObject.getString("fast_food_restaurant_price");
                            String fast_food_restaurant_time_delivery = jsonObject.getString("fast_food_restaurant_time_delivery");
                            String fast_food_restaurant_rating = jsonObject.getString("fast_food_restaurant_rating");

                            list.add(new pojo_My_Food(category_type_fast_food,fast_food_restaurant_image,fast_food_restaurant_name,fast_food_restaurant_thali_name,fast_food_restaurant_desc,fast_food_restaurant_price,fast_food_restaurant_time_delivery,fast_food_restaurant_rating));
                        }

                        adapter = new MyFoodAdapter(list,MyFoodActivity.this,tv_no_record);
                        lv_my_food.setAdapter(adapter);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }

                @Override
                public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                    Toast.makeText(MyFoodActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
                }
            });
        }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(MyFoodActivity.this, HomePage.class));
        finish();
    }
}
