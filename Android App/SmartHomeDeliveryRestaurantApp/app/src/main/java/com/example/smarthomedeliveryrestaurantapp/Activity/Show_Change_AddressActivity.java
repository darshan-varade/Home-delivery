package com.example.smarthomedeliveryrestaurantapp.Activity;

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

import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.HomePage;
import com.example.smarthomedeliveryrestaurantapp.LoginActivity;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.RegistrationActivity;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class Show_Change_AddressActivity extends AppCompatActivity {

    EditText txt_address;
    Button btn_confirm_address,btn_change_address;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    double lat,longi;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show__change__address);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        txt_address = findViewById(R.id.txt_show_address);
        btn_confirm_address = findViewById(R.id.btn_confirm_address);
        btn_change_address = findViewById(R.id.btn_change_address);
        progress = findViewById(R.id.progress);

        txt_address.setText(getIntent().getStringExtra("address"));

        Intent intent = getIntent();
        if (intent!=null)
        {
            Bundle params = intent.getExtras();
            if (params!=null)
            {
                lat = params.getDouble("latitude");
                longi = params.getDouble("longitude");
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
                startActivity(new Intent(Show_Change_AddressActivity.this, AddRestaurantAddressThroughMapActivity.class));
                finish();
            }
        });
    }

    private void adduseraddress() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        params.put("address",txt_address.getText().toString());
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
                        Toast.makeText(Show_Change_AddressActivity.this, "Address successfully added", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(Show_Change_AddressActivity.this, HomePage.class));
                        finish();
                    }
                    else {
                        Toast.makeText(Show_Change_AddressActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Show_Change_AddressActivity.this, "Could not connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(Show_Change_AddressActivity.this, AddRestaurantAddressThroughMapActivity.class));
        finish();
    }

}
