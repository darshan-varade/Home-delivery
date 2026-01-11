package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;
import de.hdodenhof.circleimageview.CircleImageView;

public class MyProfileScreen extends AppCompatActivity {

    ImageView img_my_profile;
    TextView txt_name,txt_mobile_no,txt_email,txt_username;
    ProgressBar progress;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

//    public static String OnlineImageAddress = "http://192.168.43.45:80/smart_home_delivery/upload/aaa.jpg";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile_screen);

        setTitle("My Profile");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        img_my_profile = findViewById(R.id.img_my_profile);
        txt_name = findViewById(R.id.txt_my_profile_user_name);
        txt_mobile_no = findViewById(R.id.txt_my_profile_user_mobile_no);
        txt_email = findViewById(R.id.txt_my_profile_email);
        txt_username = findViewById(R.id.txt_my_profile_username);
        progress = findViewById(R.id.progress);
        tv_no_record = findViewById(R.id.tv_no_record);

        getMyProfile();

    }

    private void getMyProfile() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        client.post(Config.url_get_my_profile, params, new JsonHttpResponseHandler() {

                    @Override
                    public void onStart() {
                        progress.setVisibility(View.VISIBLE);
                        super.onStart();
                    }

//                    @Override
                    public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                        progress.setVisibility(View.GONE);

                        try {
                            JSONArray jsonArray = response.getJSONArray("getMyProfile");
                            for (int i = 0; i <jsonArray.length(); i++)
                            {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                String image = jsonObject.getString("image");
                                String name = jsonObject.getString("name");
                                String mobile_no = jsonObject.getString("mobile_no");
                                String email = jsonObject.getString("email");
                                String username = jsonObject.getString("username");

                                Picasso.with(MyProfileScreen.this).load(Config.OnlineImageAddress+""+image).placeholder(R.drawable.profileimage).error(R.drawable.image_not_load).into(img_my_profile);

                                txt_name.setText(name);
                                txt_mobile_no.setText(mobile_no);
                                txt_email.setText(email);
                                txt_username.setText(username);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        Toast.makeText(MyProfileScreen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(MyProfileScreen.this,HomePage.class));
        finish();
    }
}
