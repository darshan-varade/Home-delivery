package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.AdapterClass.SouthIndianAdapter;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_South_Indian;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class South_indian_Restaurant_Screen extends AppCompatActivity {

//    CardView cardView;
//    TextView txt_restaurant_name,txt_restaurant_dish_name,txt_restaurant_desc,txt_rate_per_person,txt_timing;
//    ImageView img_dish;
//    RatingBar dish_rating;

    List<pojo_South_Indian> list;
    SouthIndianAdapter adapter;
    TextView tv_no_record;
    ListView lv_south_indian;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_south_indian__restaurant__screen);

        setTitle("South Indian Restaurant");

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);

        list = new ArrayList<>();
        lv_south_indian = findViewById(R.id.lv_south_indian_veg);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getSouthIndian();


//        txt_restaurant_name = findViewById(R.id.txt_south_indian_restaurant1_name);
//        txt_restaurant_dish_name = findViewById(R.id.txt_south_indian_restaurant1_dish_name);
//        txt_restaurant_desc = findViewById(R.id.txt_south_indian_restaurant1_desc);
//        txt_rate_per_person = findViewById(R.id.txt_south_indian_restaurant1_rate_per_person);
//        txt_timing = findViewById(R.id.txt_south_indian_restaurant1_time);
//
//        img_dish = findViewById(R.id.img_south_indian_restaurant1);
//        dish_rating = findViewById(R.id.rating_south_indian_restaurant1);
//
//        cardView = findViewById(R.id.south_indian_cardview1);
//        cardView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//                Intent intent = new Intent(South_indian_Restaurant_Screen.this, SingleItem.class);
//                intent.putExtra("restaurant_name",txt_restaurant_name.getText().toString());
//                intent.putExtra("dish_name",txt_restaurant_dish_name.getText().toString());
//                intent.putExtra("dish_desc",txt_restaurant_desc.getText().toString());
//                intent.putExtra("dish_rate",txt_rate_per_person.getText().toString());
//                intent.putExtra("dish_timing",txt_timing.getText().toString());
//                startActivity(intent);
//            }
//        });
    }

    private void getSouthIndian() {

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

                        list.add(new pojo_South_Indian(category_type_south_indian,south_indian_restaurant_image,
                                south_indian_restaurant_name, south_indian_restaurant_thali_name,food_weight,south_indian_restaurant_desc,
                                south_indian_restaurant_price, south_indian_restaurant_time_delivery,south_indian_restaurant_rating));
                    }

                    adapter = new SouthIndianAdapter(list,South_indian_Restaurant_Screen.this,tv_no_record);
                    lv_south_indian.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(South_indian_Restaurant_Screen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onBackPressed() {

        startActivity(new Intent(South_indian_Restaurant_Screen.this, HomePage.class));
        finish();
    }
}
