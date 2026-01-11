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
import com.niksample.smarthomedelivery.AdapterClass.PureVegAdaper;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.niksample.smarthomedelivery.pojoClass.pojo_Pure_Veg;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class Pure_Veg_Restaurant_Screen extends AppCompatActivity {

//    CardView cardView1,cardView2,cardView3,cardView4;
//    TextView txt_restaurant_name1,txt_restaurant_dish_name1,txt_restaurant_desc1,txt_rate_per_person1,txt_timing1;
//    TextView txt_restaurant_name2,txt_restaurant_dish_name2,txt_restaurant_desc2,txt_rate_per_person2,txt_timing2;
//    ImageView img_dish1,img_dish2;
//    RatingBar dish_rating;

    List<pojo_Pure_Veg> list;
    PureVegAdaper adapter;
    TextView tv_no_record;
    ListView lv_pure_veg;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pure__veg__restaurant__screen);

        setTitle("Pure Vegetarial Restaurant");

        //Remove the action bar and set image below the status bar
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);


        list = new ArrayList<>();
        lv_pure_veg = findViewById(R.id.lv_pure_veg);
        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        getPureVeg();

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


                        list.add(new pojo_Pure_Veg(category_type_veg,pure_veg_restaurant_image,pure_veg_restaurant_name,
                                pure_veg_restaurant_thali_name,food_weight,pure_veg_restaurant_desc, pure_veg_restaurant_price,
                                pure_veg_restaurant_time_delivery,pure_veg_restaurant_rating));
                    }

                    adapter = new PureVegAdaper(list,Pure_Veg_Restaurant_Screen.this,tv_no_record);
                    lv_pure_veg.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Pure_Veg_Restaurant_Screen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {

        //Intent 1
        startActivity(new Intent(Pure_Veg_Restaurant_Screen.this, HomePage.class));
        finish();
    }
}
