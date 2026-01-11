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
import com.niksample.smarthomedelivery.AdapterClass.FastFoodAdapter;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_Fast_Food;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class Fast_Food_Restaurant_Screen extends AppCompatActivity {

//    CardView cardView;
//    TextView txt_restaurant_name,txt_restaurant_dish_name,txt_restaurant_desc,txt_rate_per_person,txt_timing;
//    ImageView img_dish;
//    RatingBar dish_rating;

    List<pojo_Fast_Food> list;
    FastFoodAdapter adapter;
    TextView tv_no_record;
    ListView lv_fast_food;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fast__food__restaurant__screen);

        setTitle("Fast Food Restaurant");

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);

        list = new ArrayList<>();
        lv_fast_food = findViewById(R.id.lv_fast_food);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getFastFood();


//        txt_restaurant_name = findViewById(R.id.txt_fast_food_restaurant1_name);
//        txt_restaurant_dish_name = findViewById(R.id.txt_fast_food_restaurant1_dish_name);
//        txt_restaurant_desc = findViewById(R.id.txt_fast_food_restaurant1_desc);
//        txt_rate_per_person = findViewById(R.id.txt_fast_food_restaurant1_rate_per_person);
//        txt_timing = findViewById(R.id.txt_fast_food_restaurant1_time);
//
//        img_dish = findViewById(R.id.img_fast_food_restaurant1);
//        dish_rating = findViewById(R.id.rating_fast_food_restaurant1);
//
//        cardView = findViewById(R.id.fast_food_cardview1);
//        cardView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//
//                Intent intent = new Intent(Fast_Food_Restaurant_Screen.this, SingleItem.class);
//                intent.putExtra("restaurant_name",txt_restaurant_name.getText().toString());
//                intent.putExtra("dish_name",txt_restaurant_dish_name.getText().toString());
//                intent.putExtra("dish_desc",txt_restaurant_desc.getText().toString());
//                intent.putExtra("dish_rate",txt_rate_per_person.getText().toString());
//                intent.putExtra("dish_timing",txt_timing.getText().toString());
//                startActivity(intent);
//            }
//        });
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

                        list.add(new pojo_Fast_Food(category_type_fast_food,fast_food_restaurant_image,fast_food_restaurant_name,
                                fast_food_restaurant_thali_name,food_weight,fast_food_restaurant_desc,fast_food_restaurant_price,
                                fast_food_restaurant_time_delivery,fast_food_restaurant_rating));
                    }

                    adapter = new FastFoodAdapter(list,Fast_Food_Restaurant_Screen.this,tv_no_record);
                    lv_fast_food.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Fast_Food_Restaurant_Screen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public void onBackPressed() {

        startActivity(new Intent(Fast_Food_Restaurant_Screen.this, HomePage.class));
        finish();
    }
}
