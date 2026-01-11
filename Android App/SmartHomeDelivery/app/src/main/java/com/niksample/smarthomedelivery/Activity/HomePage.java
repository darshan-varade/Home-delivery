package com.niksample.smarthomedelivery.Activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.os.Handler;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.navigation.ui.AppBarConfiguration;

import com.google.android.material.navigation.NavigationView;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.LoginScreen;
import com.niksample.smarthomedelivery.R;
import com.squareup.picasso.Picasso;

import androidx.drawerlayout.widget.DrawerLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ViewFlipper;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class HomePage extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    boolean doubletap = false;

    ViewFlipper flipper;
    private static Handler handler = new Handler();

    CardView hori_cardview1,hori_cardview2,hori_cardview3,hori_cardview4;

//    SearchView searchView;
    TextView tv_no_record;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    ImageView img_veg_restaurant_image,img_non_veg_restaurant_image,img_south_indian_restaurant_image,img_fast_food_restaurant_image;
    TextView txt_category_type_pure_veg,txt_category_type_non_veg,txt_category_type_south_indian,txt_category_type_fast_food;
    TextView txt_veg_restaurant_name,txt_non_veg_restaurant_name,txt_south_indian_restaurant_name,txt_fast_food_restaurant_name;
    TextView txt_veg_restaurant_desc,txt_non_veg_restaurant_desc,txt_south_indian_restaurant_desc,txt_fast_food_restaurant_desc;
    RatingBar rating_veg_restaurant,rating_non_veg_restaurant,rating_south_indian_restaurant,rating_fast_food_restaurant;

    Button btn_view_veg_restaurant,btn_view_non_veg_restaurant,btn_view_south_indian_restaurant,btn_view_fast_food_restaurant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        setTitle("Smart Home Delivery");

        SharedPreferences sharedPreferences = getSharedPreferences("prefs",MODE_PRIVATE);
        boolean firsttime = sharedPreferences.getBoolean("firsttime",true);

        if (firsttime)
        {
            welcome();
        }

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

//        searchView = findViewById(R.id.home_searchview);
        hori_cardview1 = findViewById(R.id.hori_cardview1);
        hori_cardview2 = findViewById(R.id.hori_cardview2);
        hori_cardview3 = findViewById(R.id.hori_cardview3);
        hori_cardview4 = findViewById(R.id.hori_cardview4);

//
//        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
//            @Override
//            public boolean onQueryTextSubmit(String query) {
//                return false;
//            }
//
//            @Override
//            public boolean onQueryTextChange(String newText) {
//
//                return false;
//            }
//        });

        hori_cardview1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomePage.this, Pure_Veg_Restaurant_Screen.class));
                finish();
            }
        });

        hori_cardview2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomePage.this, Non_Veg_Restaurant_Screen.class));
                finish();
            }
        });

        hori_cardview3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomePage.this, South_indian_Restaurant_Screen.class));
                finish();
            }
        });

        hori_cardview4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(HomePage.this, Fast_Food_Restaurant_Screen.class));
                finish();
            }
        });


//        FloatingActionButton fab = findViewById(R.id.fab);
//        fab.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
//                        .setAction("Action", null).show();
//            }
//        });
        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow,
                R.id.nav_tools, R.id.nav_share, R.id.nav_send)
                .setDrawerLayout(drawer)
                .build();
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
//        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
//        NavigationUI.setupWithNavController(navigationView, navController);

        //slideshow start
        flipper = (ViewFlipper) findViewById(R.id.viewFlipper1);

        flipper.setOnTouchListener(new View.OnTouchListener() {
            float x1 = 0, x2, y1 = 0, y2, dx, dy;
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                String direction;
                switch(event.getAction()) {
                    case(MotionEvent.ACTION_DOWN):
                        x1 = event.getX();
                        y1 = event.getY();
                        break;
                    case(MotionEvent.ACTION_UP): {
                        x2 = event.getX();
                        y2 = event.getY();
                        dx = x2-x1;
                        dy = y2-y1;
                        // Use dx and dy to determine the direction
                        if(Math.abs(dx) > Math.abs(dy)) {
                            if(dx>0)  {
                                direction = "right";
                            } else {
                                direction = "left";
                            }
                            slideFipper(direction);
                        } else {
                            if(dy>0) direction = "down";
                            else direction = "up";
                        }
                    }
                }
                v.performClick();
                return true;
            }
        });

//        list = new ArrayList<>();
//        lv_homepage_cardview_vertical_list = findViewById(R.id.lv_homepage_cardview_vertical);


        img_veg_restaurant_image = findViewById(R.id.img_veg_restaurant_image);
        img_non_veg_restaurant_image = findViewById(R.id.img_non_veg_restaurant_image);
        img_south_indian_restaurant_image = findViewById(R.id.img_south_indian_restaurant_image);
        img_fast_food_restaurant_image = findViewById(R.id.img_fast_food_restaurant_image);

        txt_category_type_pure_veg = findViewById(R.id.txt_category_type_pure_veg);
        txt_veg_restaurant_name = findViewById(R.id.txt_veg_restaurant_name);
        txt_veg_restaurant_desc = findViewById(R.id.txt_veg_restaurant_desc);
        rating_veg_restaurant = findViewById(R.id.rating_veg_restaurant);
        btn_view_veg_restaurant = findViewById(R.id.btn_view_all1);
        getpurevegrestaurant();

        txt_category_type_non_veg = findViewById(R.id.txt_category_type_non_veg);
        txt_non_veg_restaurant_name = findViewById(R.id.txt_non_veg_restaurant_name);
        txt_non_veg_restaurant_desc = findViewById(R.id.txt_non_veg_restaurant_desc);
        rating_non_veg_restaurant = findViewById(R.id.rating_non_veg);
        btn_view_non_veg_restaurant = findViewById(R.id.btn_view_all2);
        getnonvegrestaurant();

        txt_category_type_south_indian = findViewById(R.id.txt_category_type_south_indian);
        txt_south_indian_restaurant_name = findViewById(R.id.txt_south_indian_restaurant_name);
        txt_south_indian_restaurant_desc = findViewById(R.id.txt_south_indian_restaurant_desc);
        rating_south_indian_restaurant = findViewById(R.id.rating_south_indian);
        btn_view_south_indian_restaurant = findViewById(R.id.btn_view_all3);
        getsouthindianrestaurant();

        txt_category_type_fast_food = findViewById(R.id.txt_category_type_fast_food);
        txt_fast_food_restaurant_name = findViewById(R.id.txt_fast_food_restaurant_name);
        txt_fast_food_restaurant_desc = findViewById(R.id.txt_fast_food_restaurant_desc);
        rating_fast_food_restaurant = findViewById(R.id.rating_fast_food);
        btn_view_fast_food_restaurant = findViewById(R.id.btn_view_all4);
        getfastfoodrestaurant();

        tv_no_record = findViewById(R.id.tv_no_record);
        progress = findViewById(R.id.progress);

        btn_view_veg_restaurant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(HomePage.this,Pure_Veg_Restaurant_Screen.class));
                finish();
            }
        });

        btn_view_non_veg_restaurant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Non_Veg_Restaurant_Screen.class));
                finish();
            }
        });

        btn_view_south_indian_restaurant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,South_indian_Restaurant_Screen.class));
                finish();
            }
        });

        btn_view_fast_food_restaurant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomePage.this,Fast_Food_Restaurant_Screen.class));
                finish();
            }
        });

//        getHomePageCardviewVerticalList();

    }


    private void getpurevegrestaurant() {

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
                        String pure_veg_restaurant_desc = jsonObject.getString("pure_veg_restaurant_desc");
                        String pure_veg_restaurant_rating = jsonObject.getString("pure_veg_restaurant_rating");

                        txt_category_type_pure_veg.setText(category_type_veg);
                        Picasso.with(HomePage.this).load(Config.OnlineImageAddress+""+pure_veg_restaurant_image).placeholder(R.drawable.profileimage)
                                .error(R.drawable.image_not_load).into(img_veg_restaurant_image);
                        txt_veg_restaurant_name.setText(pure_veg_restaurant_name);
                        txt_veg_restaurant_desc.setText(pure_veg_restaurant_desc);
                        rating_veg_restaurant.setRating(Float.parseFloat(pure_veg_restaurant_rating));

                        //                        list.add(new pojo_HomePage_Cardview_Vertical(category_type,restaurant_name,restaurant_desc,restaurant_rating));
                    }

//                    adapter = new HomePageCardviewVerticalAdapter(list,HomePage.this,tv_no_record);
//                    lv_homepage_cardview_vertical_list.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(HomePage.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }


    private void getnonvegrestaurant() {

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
                        String non_veg_restaurant_desc = jsonObject.getString("non_veg_restaurant_desc");
                        String non_veg_restaurant_rating = jsonObject.getString("non_veg_restaurant_rating");

                        txt_category_type_non_veg.setText(category_type_non_veg);
                        Picasso.with(HomePage.this).load(Config.OnlineImageAddress+""+non_veg_restaurant_image).placeholder(R.drawable.profileimage)
                                .error(R.drawable.image_not_load).into(img_non_veg_restaurant_image);
                        txt_non_veg_restaurant_name.setText(non_veg_restaurant_name);
                        txt_non_veg_restaurant_desc.setText(non_veg_restaurant_desc);
                        rating_non_veg_restaurant.setRating(Float.parseFloat(non_veg_restaurant_rating));

                        //                        list.add(new pojo_HomePage_Cardview_Vertical(category_type,restaurant_name,restaurant_desc,restaurant_rating));
                    }

//                    adapter = new HomePageCardviewVerticalAdapter(list,HomePage.this,tv_no_record);
//                    lv_homepage_cardview_vertical_list.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(HomePage.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void getsouthindianrestaurant() {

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
                        String south_indian_restaurant_desc = jsonObject.getString("south_indian_restaurant_desc");
                        String south_indian_restaurant_rating = jsonObject.getString("south_indian_restaurant_rating");

                        txt_category_type_south_indian.setText(category_type_south_indian);
                        Picasso.with(HomePage.this).load(Config.OnlineImageAddress+""+south_indian_restaurant_image).placeholder(R.drawable.profileimage)
                                .error(R.drawable.image_not_load).into(img_south_indian_restaurant_image);
                        txt_south_indian_restaurant_name.setText(south_indian_restaurant_name);
                        txt_south_indian_restaurant_desc.setText(south_indian_restaurant_desc);
                        rating_south_indian_restaurant.setRating(Float.parseFloat(south_indian_restaurant_rating));

                        //                        list.add(new pojo_HomePage_Cardview_Vertical(category_type,restaurant_name,restaurant_desc,restaurant_rating));
                    }

//                    adapter = new HomePageCardviewVerticalAdapter(list,HomePage.this,tv_no_record);
//                    lv_homepage_cardview_vertical_list.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(HomePage.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });


    }

    private void getfastfoodrestaurant() {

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
                        String fast_food_restaurant_desc = jsonObject.getString("fast_food_restaurant_desc");
                        String fast_food_restaurant_rating = jsonObject.getString("fast_food_restaurant_rating");

                        txt_category_type_fast_food.setText(category_type_fast_food);
                        Picasso.with(HomePage.this).load(Config.OnlineImageAddress+""+fast_food_restaurant_image).placeholder(R.drawable.profileimage)
                                .error(R.drawable.image_not_load).into(img_fast_food_restaurant_image);
                        txt_fast_food_restaurant_name.setText(fast_food_restaurant_name);
                        txt_fast_food_restaurant_desc.setText(fast_food_restaurant_desc);
                        rating_fast_food_restaurant.setRating(Float.parseFloat(fast_food_restaurant_rating));

                        //                        list.add(new pojo_HomePage_Cardview_Vertical(category_type,restaurant_name,restaurant_desc,restaurant_rating));
                    }

//                    adapter = new HomePageCardviewVerticalAdapter(list,HomePage.this,tv_no_record);
//                    lv_homepage_cardview_vertical_list.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(HomePage.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    public void slideFipper(final String direction){
        final Animation no_next = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.no_next);
        final Animation no_previuos = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.no_previous);
        handler.post(new Runnable(){
            public void run(){
                int currentView = flipper.getDisplayedChild();
                if (direction.equalsIgnoreCase("left")) {
                    //left
                    if (currentView < 2) {
                        flipper.setInAnimation(getApplicationContext(), R.anim.enter);
                        flipper.setOutAnimation(getApplicationContext(), R.anim.exit);
                        flipper.showNext();
                    } else {
                        flipper.startAnimation(no_next);
                    }
                } else {
                    //right
                    if (currentView > 0) {
                        flipper.setInAnimation(getApplicationContext(),R.anim.pop_enter);
                        flipper.setOutAnimation(getApplicationContext(), R.anim.pop_exit);
                        flipper.showPrevious();
                    } else {
                        flipper.startAnimation(no_previuos);
                    }
                }
            }
        });
    }

    //slideshow end

    private void welcome() {
        AlertDialog.Builder ad = new AlertDialog.Builder(this);
        ad.setTitle("Smart Home Delivery");
        ad.setMessage("Welcome to Smart Home Delivery");
        ad.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).create().show();

        SharedPreferences sharedPreferences = getSharedPreferences("prefs",MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("firsttime",false);
        editor.apply();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home_page, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId())
        {
            case R.id.menu_action_my_profile:
                startActivity(new Intent(HomePage.this,MyProfileScreen.class));
                finish();
                return true;

            case R.id.menu_action_my_order:
                startActivity(new Intent(HomePage.this,MyOrderActivity.class));
                finish();
                return true;

            case R.id.menu_action_my_address:
                startActivity(new Intent(HomePage.this,ShowMyAddressActivity.class));
                finish();
                return true;

            case R.id.menu_action_logout:
                logout();
                return true;

            default:
                return super.onOptionsItemSelected(item);
        }

    }

    public void logout()
    {
        AlertDialog.Builder ad = new AlertDialog.Builder(this);
        ad.setTitle("Logout");
        ad.setMessage("Are you sure for logout");
        ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                startActivity(new Intent(HomePage.this, LoginScreen.class));
                finish();
            }
        }).create().show();
    }

    //    @Override
//    public boolean onSupportNavigateUp() {
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment);
//        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
//                || super.onSupportNavigateUp();
//    }

    @Override
    public void onBackPressed() {
        if (doubletap)
        {
            super.onBackPressed();
        }
        else
        {
            Toast.makeText(this, "Please Press again to exit the app", Toast.LENGTH_SHORT).show();
            doubletap = true;
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    doubletap = false;
                }
            },2000);
        }

    }
}
