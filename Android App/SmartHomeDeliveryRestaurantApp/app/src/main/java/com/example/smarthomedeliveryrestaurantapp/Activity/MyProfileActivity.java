package com.example.smarthomedeliveryrestaurantapp.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.HomePage;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MyProfileActivity extends AppCompatActivity {


    ImageView img_my_profile;
    TextView txt_restaurant_name,txt_restaurant_category_type,txt_restaurant_mobile_no,txt_restaurant_email,txt_restaurant_username;
    ProgressBar progress;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);

        setTitle("My Profile");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        img_my_profile = findViewById(R.id.img_my_profile);
        txt_restaurant_category_type = findViewById(R.id.txt_my_profile_restaurant_category_type);
        txt_restaurant_name = findViewById(R.id.txt_my_profile_restaurant_name);
        txt_restaurant_email = findViewById(R.id.txt_my_profile_restaurant_email);
        txt_restaurant_mobile_no = findViewById(R.id.txt_my_profile_restaurant_mobile_no);
        txt_restaurant_username = findViewById(R.id.txt_my_profile_username);
        progress = findViewById(R.id.progress);
        tv_no_record = findViewById(R.id.tv_no_record);

        getMyProfile();

    }

    private void getMyProfile() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",null));
        client.post(Config.url_restaurant_profile,params,new JsonHttpResponseHandler(){

                    @Override
                    public void onStart() {
                        progress.setVisibility(View.VISIBLE);
                        super.onStart();
                    }

                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                        progress.setVisibility(View.GONE);

                        try {
                            JSONArray jsonArray = response.getJSONArray("getMyProfile");
                            for (int i=0;i<jsonArray.length();i++)
                            {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                String image = jsonObject.getString("restaurant_image");
                                String category_type = jsonObject.getString("category_type");
                                String restaurant_name = jsonObject.getString("restaurant_name");
                                String restaurant_mobile_no = jsonObject.getString("mobile_no");
                                String restaurant_email = jsonObject.getString("email");
                                String username = jsonObject.getString("username");

                                Picasso.with(MyProfileActivity.this).load(Config.OnlineImageAddress+""+image).into(img_my_profile);

                                txt_restaurant_category_type.setText(category_type);
                                txt_restaurant_name.setText(restaurant_name);
                                txt_restaurant_email.setText(restaurant_email);
                                txt_restaurant_mobile_no.setText(restaurant_mobile_no);
                                txt_restaurant_username.setText(username);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {

                    }
                }

        );

    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(MyProfileActivity.this, HomePage.class));
        finish();
    }
}
