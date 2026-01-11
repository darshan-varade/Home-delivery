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
import com.niksample.smarthomedelivery.AdapterClass.NonVegAdapter;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_Non_Veg;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class Non_Veg_Restaurant_Screen extends AppCompatActivity {

//    TextView txt_restaurant_name1,txt_restaurant_dish_name1,txt_restaurant_desc1,txt_rate_per_person1,txt_timing1;
//    TextView txt_restaurant_name2,txt_restaurant_dish_name2,txt_restaurant_desc2,txt_rate_per_person2,txt_timing2;
//    ImageView img_dish1,img_dish2;
//    RatingBar dish_rating;

//    CardView cardView1,cardView2;

    List<pojo_Non_Veg> list;
    NonVegAdapter adapter;
    TextView tv_no_record;
    ListView lv_non_veg;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_non__veg__restaurant__screen);

        setTitle("Non Vegetarial Restaurant");

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);

        list = new ArrayList<>();
        lv_non_veg = findViewById(R.id.lv_non_veg);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getNonVeg();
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

                        list.add(new pojo_Non_Veg(category_type_non_veg,non_veg_restaurant_image,non_veg_restaurant_name,
                                non_veg_restaurant_thali_name,food_weight,non_veg_restaurant_desc,non_veg_restaurant_price,
                                non_veg_restaurant_time_delivery,non_veg_restaurant_rating));
                    }

                    adapter = new NonVegAdapter(list,Non_Veg_Restaurant_Screen.this,tv_no_record);
                    lv_non_veg.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Non_Veg_Restaurant_Screen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onBackPressed() {

        startActivity(new Intent(Non_Veg_Restaurant_Screen.this, HomePage.class));
        finish();
    }
}
