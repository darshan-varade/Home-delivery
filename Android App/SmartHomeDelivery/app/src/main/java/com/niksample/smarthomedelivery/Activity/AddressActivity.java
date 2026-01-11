package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.MapsActivity;
import com.niksample.smarthomedelivery.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class AddressActivity extends AppCompatActivity {

    EditText edt_address;
    Button btn_confirm_address,btn_change_address;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    double lat,longi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        setTitle("My Address");

        edt_address = findViewById(R.id.txt_show_address);
        btn_confirm_address = findViewById(R.id.btn_confirm_address);
        btn_change_address = findViewById(R.id.btn_change_address);
        progress = findViewById(R.id.progress);

        edt_address.setText(getIntent().getStringExtra("address"));

        Intent intent = getIntent();
        if (intent!=null)
        {
            Bundle params = intent.getExtras();
            if (params!=null)
            {
                lat = params.getDouble("doubleA");
                longi = params.getDouble("doubleB");
                Toast.makeText(this, ""+lat+""+longi, Toast.LENGTH_SHORT).show();
            }
        }

        btn_confirm_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                adduseraddress();

            }
        });

        btn_change_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AddressActivity.this, MapsActivity.class));
                finish();
            }
        });
    }

    private void adduseraddress() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        params.put("order_restaurant_name",preferences.getString("order_restaurant_name",null));
        params.put("address",edt_address.getText().toString());
        params.put("latitude",lat);
        params.put("longitude",longi);
        client.post(Config.url_add_address, params,new JsonHttpResponseHandler() {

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
                        Toast.makeText(AddressActivity.this, "Address successfully added", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(AddressActivity.this, HomePage.class));
                        finish();
                    }
                    else {
                        Toast.makeText(AddressActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddressActivity.this, "Could not connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(AddressActivity.this, MapsActivity.class));
        finish();
    }
}
