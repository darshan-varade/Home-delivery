package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.MapsActivity;
import com.niksample.smarthomedelivery.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class ShowMyAddressActivity extends AppCompatActivity {

    TextView txt_show_my_address;
    Button btn_change_address;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_my_address);

        setTitle("Show My Address");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        txt_show_my_address = findViewById(R.id.txt_show_my_address);
        btn_change_address = findViewById(R.id.btn_change_address);
        progress = findViewById(R.id.progress);

        btn_change_address.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(ShowMyAddressActivity.this, MapsActivity.class));
                finish();
            }
        });

        showMyAddress();
    }

    private void showMyAddress() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",preferences.getString("username",""));
        client.post(Config.url_get_user_address, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);

                try {
                    JSONArray jsonArray = response.getJSONArray("getUserAddress");
                    for (int i=0; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String show_user_address = jsonObject.getString("address");

                        txt_show_my_address.setText(show_user_address);

                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(ShowMyAddressActivity.this, "Colud not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(ShowMyAddressActivity.this,HomePage.class));
        finish();
    }
}
