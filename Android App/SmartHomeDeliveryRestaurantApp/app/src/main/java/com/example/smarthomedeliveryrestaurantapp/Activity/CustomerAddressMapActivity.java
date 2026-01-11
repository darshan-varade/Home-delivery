package com.example.smarthomedeliveryrestaurantapp.Activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Button;


import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class CustomerAddressMapActivity extends AppCompatActivity implements OnMapReadyCallback {

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    private GoogleMap map;
    private final float DEFAULT_ZOOM = 16;

    private MarkerOptions restaurant_marker,user_marker;
    private Polyline currentPolyline;
    Button btn_getDirection;
    List<MarkerOptions> markerOptionsList = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_address_map);

        setTitle("Order Location");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.customer_map);
        mapFragment.getMapAsync(this);

        btn_getDirection = findViewById(R.id.btn_get_direction);



    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        map = googleMap;
        map.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        map.getUiSettings().isCompassEnabled();
        map.getUiSettings().isZoomGesturesEnabled();
        map.getUiSettings().isZoomControlsEnabled();



        //Initialize Google Play Serviceso
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                map.setMyLocationEnabled(true);
            } else {
                map.setMyLocationEnabled(true);
            }

            getmyaddress();
        }
    }

    private void getmyaddress() {
            AsyncHttpClient client = new AsyncHttpClient();
            RequestParams params = new RequestParams();

            params.put("username", preferences.getString("username", null));
            client.post(Config.url_customer_address, params, new JsonHttpResponseHandler() {

                        @Override
                        public void onSuccess(int statusCode, Header[] headers, JSONObject response) {

                            try {
                                JSONArray jsonArray = response.getJSONArray("getuserslocation");
                                for (int i = 0; i < jsonArray.length(); i++) {
                                    JSONObject jsonObject = jsonArray.getJSONObject(i);
                                    String username = jsonObject.getString("username");
                                    String restaurant_address = jsonObject.getString("restaurant_address");
                                    Double restaurant_latitude = Double.valueOf(jsonObject.getString("restaurant_latitude"));
                                    Double restsurant_longitude = Double.valueOf(jsonObject.getString("restaurant_longitude"));
                                    String user_address = jsonObject.getString("users_address");
                                    Double user_latitude = Double.valueOf(jsonObject.getString("users_latitude"));
                                    Double user_longitude = Double.valueOf(jsonObject.getString("users_longitude"));


                                    restaurant_marker = new MarkerOptions().position(new LatLng(restaurant_latitude, restsurant_longitude)).title(String.valueOf("Restaurant Address: "+restaurant_address));
                                    user_marker = new MarkerOptions().position(new LatLng(user_latitude, user_longitude)).title(String.valueOf("Customer Address: "+user_address));

                                    restaurant_marker.icon(BitmapDescriptorFactory.fromResource(R.drawable.shop_marker));
                                    LatLng latLng = new LatLng(restaurant_latitude,restsurant_longitude);
                                    LatLng latLng1 = new LatLng(user_latitude, user_longitude);
                                    user_marker.icon(BitmapDescriptorFactory.fromResource(R.drawable.user_marker));
                                    map.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng,DEFAULT_ZOOM));
                                    map.addMarker(restaurant_marker);
                                    map.addMarker(user_marker);

                                    PolylineOptions polylineOptions = new PolylineOptions().add(latLng).add(latLng1).width(5).color(Color.BLUE)
                                            .geodesic(true);
                                    map.addPolyline(polylineOptions);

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

        startActivity(new Intent(CustomerAddressMapActivity.this, ViewOrderActivity.class));
        finish();
}

}
