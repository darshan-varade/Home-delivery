package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.AdapterClass.SingleItemSuggestionItemAdapter;
import com.niksample.smarthomedelivery.Comman.BitmapHelper;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.Payment_GatewayScreen;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.Thank_YouScreen;
import com.niksample.smarthomedelivery.pojoClass.pojo_Single_Item_Suggestion_Item;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class SingleItem extends AppCompatActivity {

    TextView txt_category_type,txt_restaurant_name,txt_dish_name,txt_dish_desc,txt_dish_price,txt_time_delivery;
    ImageView img_dish;
    CheckBox chk_drone_delivery_availible;
    Button btn_add_address,btn_place_order;
    RatingBar rating_restaurant;

    LinearLayout ll_add_customer_review;

    List<pojo_Single_Item_Suggestion_Item> list;
    SingleItemSuggestionItemAdapter adapter;
    TextView tv_no_record;
    ListView lv_single_item_suggestion_item;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public static String food_weight = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        setContentView(R.layout.activity_single_item);
        super.onCreate(savedInstanceState);

        if (getSupportActionBar() != null)
        {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        getSupportActionBar().setTitle(getIntent().getStringExtra("restaurant_dish_name"));

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();
        txt_category_type = findViewById(R.id.txt_category_type_single_item);
        txt_restaurant_name = findViewById(R.id.txt_restaurant_name);
        txt_dish_name = findViewById(R.id.txt_item_name);
        txt_dish_desc = findViewById(R.id.txt_item_desc);
        txt_dish_price = findViewById(R.id.txt_item_rate_per_person);
        txt_time_delivery = findViewById(R.id.txt_item_time);
        rating_restaurant = findViewById(R.id.rating_single_order);
        chk_drone_delivery_availible = findViewById(R.id.chk_drone_delivery_availiable);
        btn_add_address = findViewById(R.id.btn_add_address);
        btn_place_order = findViewById(R.id.btn_place_order);

        img_dish = findViewById(R.id.img_single_dish);

        ll_add_customer_review = findViewById(R.id.l3);

        ll_add_customer_review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SingleItem.this, Review_RatingScreen.class));
                finish();
            }
        });


        txt_category_type.setText(getIntent().getStringExtra("category_type"));
        Picasso.with(SingleItem.this).load(Config.OnlineImageAddress+""+getIntent().getStringExtra("restaurant_dish_image"))
                .error(R.drawable.image_not_load).into(img_dish);


        txt_restaurant_name.setText(getIntent().getStringExtra("restaurant_name"));
        txt_dish_name.setText(getIntent().getStringExtra("restaurant_dish_name"));
        txt_dish_desc.setText(getIntent().getStringExtra("restaurant_dish_desc"));
        txt_dish_price.setText("Price: \u20B9"+getIntent().getStringExtra("restaurant_dish_price"));
        txt_time_delivery.setText("Time In Min: "+getIntent().getStringExtra("restaurant_dish_time_delivery"));
        rating_restaurant.setRating(Float.parseFloat((getIntent().getStringExtra("restaurant_dish_rating"))));
        food_weight = getIntent().getStringExtra("food_weight");
        if (food_weight.equals("1"))
        {
            chk_drone_delivery_availible.setVisibility(View.VISIBLE);
        }
//        Toast.makeText(this, ""+rating_restaurant.getRating(), Toast.LENGTH_SHORT).show();

        editor.putString("order_category_type",txt_category_type.getText().toString());
        editor.putString("order_restaurant_name",txt_restaurant_name.getText().toString());
        editor.putString("order_dish_name",txt_dish_name.getText().toString());
//        editor.putString("food_weight",food_weight);
        editor.putString("order_dish_desc",txt_dish_desc.getText().toString());
        editor.putString("order_dish_price",txt_dish_price.getText().toString());
        editor.putString("order_time_delivery",txt_time_delivery.getText().toString());
        editor.putString("order_dish_rating", String.valueOf(rating_restaurant.getRating())).commit();
//                Toast.makeText(SingleItem.this, ""+rating_restaurant.getRating(), Toast.LENGTH_LONG).show();

        btn_place_order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingleItem.this, Payment_GatewayScreen.class);
                startActivity(intent);
            }
        });

        if (txt_category_type.getText().toString().equals("PURE VEGETARIAN"))
        {
            list = new ArrayList<>();
            lv_single_item_suggestion_item = findViewById(R.id.lv_single_item_suggestion_item);
            tv_no_record = findViewById(R.id.tv_no_record);
            progress = findViewById(R.id.progress);
            getSouthIndianSuggestion();

        }

        else if (txt_category_type.getText().toString().equals("NON VEGETARIAN"))
        {
            list = new ArrayList<>();
            lv_single_item_suggestion_item = findViewById(R.id.lv_single_item_suggestion_item);
            tv_no_record = findViewById(R.id.tv_no_record);
            progress = findViewById(R.id.progress);

            getFastFood();
        }

        else if (txt_category_type.getText().toString().equals("SOUTH INDIAN"))
        {
            list = new ArrayList<>();
            lv_single_item_suggestion_item = findViewById(R.id.lv_single_item_suggestion_item);
            tv_no_record = findViewById(R.id.tv_no_record);
            progress = findViewById(R.id.progress);
            getPureVeg();
        }

        else if (txt_category_type.getText().toString().equals("FAST FOOD"))
        {
            list = new ArrayList<>();
            lv_single_item_suggestion_item = findViewById(R.id.lv_single_item_suggestion_item);
            tv_no_record = findViewById(R.id.tv_no_record);
            progress = findViewById(R.id.progress);

            getNonVeg();
        }




        btn_add_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SingleItem.this, PermissionActivity.class));
                finish();
            }
        });

    }

    private void getPureVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

//        params.put("election_state",preferences.getString("election_state",""));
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
                        String food_weight = jsonObject.getString("food_weight");
                        String pure_veg_restaurant_desc = jsonObject.getString("pure_veg_restaurant_desc");
                        String pure_veg_restaurant_price = jsonObject.getString("pure_veg_restaurant_price");
                        String pure_veg_restaurant_time_delivery = jsonObject.getString("pure_veg_restaurant_time_delivery");
                        String pure_veg_restaurant_rating = jsonObject.getString("pure_veg_restaurant_rating");

                        list.add(new pojo_Single_Item_Suggestion_Item(category_type_veg,pure_veg_restaurant_image,pure_veg_restaurant_name,pure_veg_restaurant_thali_name,food_weight,pure_veg_restaurant_desc,pure_veg_restaurant_price,pure_veg_restaurant_time_delivery,pure_veg_restaurant_rating));
                    }

                    adapter = new SingleItemSuggestionItemAdapter(list,SingleItem.this,tv_no_record);
                    lv_single_item_suggestion_item.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(SingleItem.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getNonVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

//        params.put("election_state",preferences.getString("election_state",""));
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
                        String food_weight = jsonObject.getString("food_weight");
                        String non_veg_restaurant_desc = jsonObject.getString("non_veg_restaurant_desc");
                        String non_veg_restaurant_price = jsonObject.getString("non_veg_restaurant_price");
                        String non_veg_restaurant_time_delivery = jsonObject.getString("non_veg_restaurant_time_delivery");
                        String non_veg_restaurant_rating = jsonObject.getString("non_veg_restaurant_rating");

                        list.add(new pojo_Single_Item_Suggestion_Item(category_type_non_veg,non_veg_restaurant_image,non_veg_restaurant_name,non_veg_restaurant_thali_name,food_weight,non_veg_restaurant_desc,non_veg_restaurant_price,non_veg_restaurant_time_delivery,non_veg_restaurant_rating));
                    }

                    adapter = new SingleItemSuggestionItemAdapter(list,SingleItem.this,tv_no_record);
                    lv_single_item_suggestion_item.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(SingleItem.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void getSouthIndianSuggestion() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

//        params.put("election_state",preferences.getString("election_state",""));
        client.post(Config.url_south_indian_restaurant, params,new JsonHttpResponseHandler() {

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
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String category_type_south_indian = jsonObject.getString("category_type_south_indian");
                        String south_indian_restaurant_image = jsonObject.getString("south_indian_restaurant_image");
                        String south_indian_restaurant_name = jsonObject.getString("south_indian_restaurant_name");
                        String south_indian_restaurant_thali_name = jsonObject.getString("south_indian_restaurant_thali_name");
                        String food_weight = jsonObject.getString("food_weight");
                        String south_indian_restaurant_desc = jsonObject.getString("south_indian_restaurant_desc");
                        String south_indian_restaurant_price = jsonObject.getString("south_indian_restaurant_price");
                        String south_indian_restaurant_time_delivery = jsonObject.getString("south_indian_restaurant_time_delivery");
                        String south_indian_restaurant_rating = jsonObject.getString("south_indian_restaurant_rating");

                        list.add(new pojo_Single_Item_Suggestion_Item(category_type_south_indian,south_indian_restaurant_image,south_indian_restaurant_name,south_indian_restaurant_thali_name,food_weight,south_indian_restaurant_desc,south_indian_restaurant_price,south_indian_restaurant_time_delivery,south_indian_restaurant_rating));
                    }

                    adapter = new SingleItemSuggestionItemAdapter(list,SingleItem.this,tv_no_record);
                    lv_single_item_suggestion_item.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(SingleItem.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }


    private void getFastFood() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

//        params.put("election_state",preferences.getString("election_state",""));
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
                        String food_weight = jsonObject.getString("food_weight");
                        String fast_food_restaurant_desc = jsonObject.getString("fast_food_restaurant_desc");
                        String fast_food_restaurant_price = jsonObject.getString("fast_food_restaurant_price");
                        String fast_food_restaurant_time_delivery = jsonObject.getString("fast_food_restaurant_time_delivery");
                        String fast_food_restaurant_rating = jsonObject.getString("fast_food_restaurant_rating");

                        list.add(new pojo_Single_Item_Suggestion_Item(category_type_fast_food,fast_food_restaurant_image,fast_food_restaurant_name,fast_food_restaurant_thali_name,food_weight,fast_food_restaurant_desc,fast_food_restaurant_price,fast_food_restaurant_time_delivery,fast_food_restaurant_rating));
                    }

                    adapter = new SingleItemSuggestionItemAdapter(list,SingleItem.this,tv_no_record);
                    lv_single_item_suggestion_item.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(SingleItem.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }


    @Override
    public void onBackPressed()
    {
        startActivity(new Intent(SingleItem.this,HomePage.class));
        finish();
    }
}
