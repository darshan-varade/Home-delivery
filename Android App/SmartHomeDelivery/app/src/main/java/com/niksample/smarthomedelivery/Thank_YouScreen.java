package com.niksample.smarthomedelivery;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Activity.AddressActivity;
import com.niksample.smarthomedelivery.Activity.HomePage;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.Comman.VolleyMultipartRequest;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

import cz.msebera.android.httpclient.Header;

public class Thank_YouScreen extends AppCompatActivity {

    ImageView img_order_place;
    TextView txt_order_received,txt_delivered_shortly;

    Animation blink;

    String category_type;
    String restaurant_name;
    String restaurant_dish_name;
    String food_weight;
    String restaurant_dish_desc;
    String restaurant_dish_price;
    String restaurant_dish_time_delivery;
    String restaurant_dish_rating;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    ImageView img_order_food;
    private Bitmap bitmap;
    private Uri filepath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thank__you_screen);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        img_order_place = findViewById(R.id.img_order_place);
        img_order_food = findViewById(R.id.img_view_order_image);  // this imageview is only used for store imageview from app to database to we dont want to image here so we set visibility to gone
        txt_order_received = findViewById(R.id.txt_order_received);
        txt_delivered_shortly = findViewById(R.id.txt_delivered_shortly);
        progress = findViewById(R.id.progress);

        blink = AnimationUtils.loadAnimation(this,R.anim.blink);
        img_order_place.setAnimation(blink);

       category_type = preferences.getString("order_category_type",null);
       restaurant_name = preferences.getString("order_restaurant_name",null);
       restaurant_dish_name = preferences.getString("order_dish_name",null);
       food_weight = preferences.getString("food_weight","");
       restaurant_dish_desc = preferences.getString("order_dish_desc",null);
       restaurant_dish_price = preferences.getString("order_dish_price",null);
       restaurant_dish_time_delivery = preferences.getString("order_time_delivery",null);
       restaurant_dish_rating = preferences.getString("order_dish_rating",null);
//       Toast.makeText(this, ""+restaurant_dish_rating, Toast.LENGTH_SHORT).show();

//        Toast.makeText(this, category_type+""+restaurant_name+""+restaurant_dish_name+""+restaurant_dish_desc
//                +""+restaurant_dish_price+""+restaurant_dish_time_delivery+""+restaurant_dish_rating, Toast.LENGTH_LONG).show();

        getPlaceOrderInfor();

    }

    private void getPlaceOrderInfor() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        params.put("category_type",category_type);
        params.put("restaurant_name",restaurant_name);
        params.put("restaurant_dish_name",restaurant_dish_name);
        params.put("food_weight",food_weight);
        params.put("restaurant_dish_desc",restaurant_dish_desc);
        params.put("restaurant_dish_price",restaurant_dish_price);
        params.put("restaurant_dish_time_delivery",restaurant_dish_time_delivery);
        params.put("restaurant_dish_rating",restaurant_dish_rating);

        client.post(Config.url_add_my_order, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);
                try {
                    String aa = response.getString("success");
                    if (aa.equals("1"))
                    {
//                        uploadBitmap(bitmap,response.getInt("lastinsertedid"));
                        Toast.makeText(Thank_YouScreen.this, "Order added Successfully", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(Thank_YouScreen.this, HomePage.class));
                        finish();
                    }
                    else {
                        Toast.makeText(Thank_YouScreen.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Thank_YouScreen.this, "Could not connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void uploadBitmap(final Bitmap bitmap, final int lastinsertedid) {

        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addorderfoodimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        startActivity(new Intent(Thank_YouScreen.this,HomePage.class));
                        finish();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("tags",""+ lastinsertedid);
                return params;
            }

            /*
             * Here we are passing image by renaming it with a unique name
             * */
            @Override
            protected Map<String, DataPart> getByteData() {
                Map<String, DataPart> params = new HashMap<>();
                long imagename = System.currentTimeMillis();
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable1(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);

    }


    public byte[] getFileDataFromDrawable1(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        return byteArrayOutputStream.toByteArray();
    }


    @Override
    public void onBackPressed() {
        startActivity(new Intent(Thank_YouScreen.this, HomePage.class));
        finish();
    }
}
