package com.example.smarthomedeliveryrestaurantapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.example.smarthomedeliveryrestaurantapp.Activity.AddRestaurantAddressThroughMapActivity;
import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.Comman.VolleyMultipartRequest;
import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import cz.msebera.android.httpclient.Header;

public class RegistrationActivity extends AppCompatActivity {

    Spinner spinner_category_type;
    ArrayAdapter<CharSequence> arrayAdapter;
    EditText edt_name,edt_email,edt_mobile_no,edt_username,edt_retype_password;
    TextInputEditText edt_password;
    Button btn_sign_up;
    Button btn_select_restaurant_image;
    Button btn_add_restaurant_address;
    TextView txt_show_selected_restaurant_addres;

    private int PICK_IMAGE_REQUEST = 1;
    private Bitmap bitmap;
    ImageView img_restaurant_image;
    private Uri filePath;

    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

//    String restaurant_address;
//    Double latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        progress = findViewById(R.id.progress);

        spinner_category_type = findViewById(R.id.spinner_category_type);
        edt_name = findViewById(R.id.edt_name);
        edt_email = findViewById(R.id.edt_email);
        edt_mobile_no = findViewById(R.id.edt_mobile_no);
        edt_username = findViewById(R.id.edt_username);
        edt_retype_password = findViewById(R.id.edt_retype_password);

        edt_password = findViewById(R.id.edt_password);
        btn_select_restaurant_image = findViewById(R.id.btn_choose_restaurant_image);
        btn_sign_up = findViewById(R.id.btn_sign_up);
//        btn_add_restaurant_address = findViewById(R.id.btn_add_restaurant_addres);
//        txt_show_selected_restaurant_addres = findViewById(R.id.edt_show_restaurant_address);
        img_restaurant_image = findViewById(R.id.img_restaurant_image);

        arrayAdapter = arrayAdapter.createFromResource(this,R.array.category_type,android.R.layout.simple_spinner_dropdown_item);
        spinner_category_type.setAdapter(arrayAdapter);

        btn_select_restaurant_image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
            }
        });

//        btn_add_restaurant_address.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                startActivity(new Intent(RegistrationActivity.this, AddRestaurantAddressThroughMapActivity.class));
//                finish();
//            }
//        });

//        txt_show_selected_restaurant_addres.setText(getIntent().getStringExtra("address"));

//        Intent intent = getIntent();
//        if (intent!=null)
//        {
//            Bundle params = intent.getExtras();
//            if (params!=null)
//            {
//                latitude = params.getDouble("latitude");
//                longitude = params.getDouble("longitude");
//                Toast.makeText(this, ""+latitude+""+longitude, Toast.LENGTH_SHORT).show();
//            }
//        }
        
        btn_sign_up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(edt_name.getText().toString().isEmpty())
                {
                    edt_name.setError("Please Enter Your Name");
                }
                else if(edt_mobile_no.getText().toString().isEmpty())
                {
                    edt_mobile_no.setError("Please Enter Your Mobile Number");
                }
                else if (edt_email.getText().toString().isEmpty())
                {
                    edt_email.setError("Please Enter Your Mail Id");
                }
                else if (edt_username.getText().toString().isEmpty())
                {
                    edt_username.setError("Enter Username");
                }
                else if (edt_password.getText().toString().isEmpty())
                {
                    edt_password.setError("Enter Strong Password");
                }
                else
                {
                    addRestaurant();
                }
            }
        });
    }

    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                img_restaurant_image.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void addRestaurant() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("category_type",spinner_category_type.getSelectedItem());
        params.put("restaurant_name",edt_name.getText().toString());
        params.put("mobile_no",edt_mobile_no.getText().toString());
        params.put("email",edt_email.getText().toString());
        params.put("username",edt_username.getText().toString());
        params.put("password",edt_password.getText().toString());

        client.post(Config.url_add_restaurant,params,new JsonHttpResponseHandler() {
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
                        uploadBitmap(bitmap,response.getInt("lastinsertedid"));
//                        Toast.makeText(RegistrationActivity.this, "Registration Succesfully Done", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(RegistrationActivity.this,LoginActivity.class));
//                        finish();
                    }
                    else
                    {
                        Toast.makeText(RegistrationActivity.this, "Already Register", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(RegistrationActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void uploadBitmap(final Bitmap bitmap,final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addrestaurantimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        try {
                            JSONObject obj = new JSONObject(new String(response.data));
                            Toast.makeText(RegistrationActivity.this,"Registration Successful",Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(RegistrationActivity.this, LoginActivity.class));
                            finish();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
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
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);

    }

    public byte[] getFileDataFromDrawable(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }



    @Override
    public void onBackPressed() {
        startActivity(new Intent(RegistrationActivity.this,LoginActivity.class));
        finish();
    }
}
