package com.niksample.smarthomedelivery;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Activity.HomePage;
import com.niksample.smarthomedelivery.Comman.Config;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginScreen extends AppCompatActivity {

    EditText edt_username;
    TextInputEditText edt_password;
    Button btn_login;
    ImageButton img_btn_register;
    TextView txt_forgot_password;

    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_screen);

         preferences = PreferenceManager.getDefaultSharedPreferences(this);
         editor = preferences.edit();

        edt_username = findViewById(R.id.edt_username);
        edt_password = findViewById(R.id.edt_password);
        btn_login = findViewById(R.id.btn_login);
        img_btn_register = findViewById(R.id.img_btn_register);
        txt_forgot_password = findViewById(R.id.txt_forgot_password);
        progress = findViewById(R.id.progress);

        edt_password.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (edt_password.getText().toString().length() > 4)
                {
                    Drawable imageView=   getDrawable(R.drawable.visibility_on);
                    imageView.setVisible(true,true);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        img_btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LoginScreen.this,RegistrationScreen.class));
                finish();
            }
        });

        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edt_username.getText().toString().isEmpty())
                {
                    edt_username.setError("Please Enter Valid Username");
                }
                else if (edt_password.getText().toString().isEmpty())
                {
                    edt_password.setError("Please Enter Valid Password");
                }
                else
                {
                    login();
                }

            }
        });
    }

    private void login()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",edt_username.getText().toString());
        params.put("password",edt_password.getText().toString());

        client.post(Config.url_login,params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);

                try {
                    editor.putString("username",edt_username.getText().toString()).commit();
                    String aa = response.getString("success");
                    if (aa.equals("1"))
                    {
                        Toast.makeText(LoginScreen.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginScreen.this,HomePage.class));
                        finish();
                    }
                    else
                    {
                        Toast.makeText(LoginScreen.this, "Incorrect Username or Password", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(LoginScreen.this, "Colud Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

}

