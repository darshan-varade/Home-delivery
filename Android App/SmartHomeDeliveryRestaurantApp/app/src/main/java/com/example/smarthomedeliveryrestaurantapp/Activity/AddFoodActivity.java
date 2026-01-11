package com.example.smarthomedeliveryrestaurantapp.Activity;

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
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.example.smarthomedeliveryrestaurantapp.Comman.Config;
import com.example.smarthomedeliveryrestaurantapp.Comman.VolleyMultipartRequest;
import com.example.smarthomedeliveryrestaurantapp.HomePage;
import com.example.smarthomedeliveryrestaurantapp.LoginActivity;
import com.example.smarthomedeliveryrestaurantapp.R;
import com.example.smarthomedeliveryrestaurantapp.RegistrationActivity;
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

public class AddFoodActivity extends AppCompatActivity {

    Spinner spinner_category_type;
    ArrayAdapter<CharSequence> arrayAdapter;
    EditText edt_food_name,edt_food_weight,edt_food_description,edt_food_price,edt_food_time_delivery,edt_food_rating;
    Button btn_add_food;

    Button btn_select_food_image;
    ImageView img_food_image;
    private int PICK_IMAGE_REQUEST = 1;
    private Bitmap bitmap;
    private Uri filePath;


    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    String category_type,restaurant_name,asd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);

        setTitle("Add Food");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        spinner_category_type = findViewById(R.id.spiner_add_food_category_type);
        edt_food_name = findViewById(R.id.edt_add_food_name);
        edt_food_weight = findViewById(R.id.edt_add_food_weight);
        edt_food_description = findViewById(R.id.edt_add_food_discription);
        edt_food_price = findViewById(R.id.edt_add_food_price);
        edt_food_time_delivery = findViewById(R.id.edt_add_food_delivery_time);
        edt_food_rating = findViewById(R.id.edt_add_food_rating);
        progress = findViewById(R.id.progress);

        btn_add_food = findViewById(R.id.btn_add_food);
        btn_select_food_image = findViewById(R.id.btn_choose_add_food_image);
        img_food_image = findViewById(R.id.img_add_food_image);

        btn_select_food_image.setOnClickListener(
                new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showFileChooser();
            }
        });

        restaurant_name = preferences.getString("restaurant_name","");
        Toast.makeText(this, ""+restaurant_name, Toast.LENGTH_SHORT).show();

        btn_add_food.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt_food_name.getText().toString().isEmpty()) {
                    edt_food_name.setError("Please Enter Your Food Name");
                }
                else if (edt_food_weight.getText().toString().isEmpty())
                {
                    edt_food_weight.setError("Please Enter Your Food Weight");
                }
                else if (edt_food_description.getText().toString().isEmpty()) {
                    edt_food_description.setError("Please Enter Your Food Description");
                } else if (edt_food_price.getText().toString().isEmpty()) {
                    edt_food_price.setError("Please Enter Your Food Price");
                } else if (edt_food_time_delivery.getText().toString().isEmpty()) {
                    edt_food_time_delivery.setError("Enter Food Required time for delivery");
                } else if (edt_food_rating.getText().toString().isEmpty()) {
                    edt_food_rating.setError("Enter Your Food Rating");
                } else {
                    asd = spinner_category_type.getSelectedItem().toString();
                    if (asd.equals("PURE VEGETARIAN"))
                    {
                        addPureVeg();
                    }
                    else if (asd.equals("NON VEGETARIAN"))
                    {
                        addNonVeg();
                    }
                    else if (asd.equals("SOUTH INDIAN"))
                    {
                        addSouthIndian();
                    }
                    else if (asd.equals("FAST FOOD"))
                    {
                        addFastFood();
                    }
//                    if (category_type.equals("PURE VEGETARIAN"))
//                    {
//                        addPureVeg();
//                    }
//                    else if (category_type.equals("NON VEGETARIAN"))
//                    {
//                        addNonVeg();
//                    }
//                    else if (category_type.equals("SOUTH INDIAN"))
//                    {
//                        addSouthIndian();
//                    }
//                    else if (category_type.equals("FAST FOOD"))
//                    {
//                        addFastFood();
//                    }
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
                img_food_image.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void addPureVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("category_type",asd);
//        Toast.makeText(this, ""+asd, Toast.LENGTH_SHORT).show();
        params.put("restaurant_name",restaurant_name);
        params.put("food_name",edt_food_name.getText().toString());
        params.put("food_weight",edt_food_weight.getText().toString());
        params.put("food_description",edt_food_description.getText().toString());
        params.put("food_price",edt_food_price.getText().toString());
        params.put("food_time_delivery",edt_food_time_delivery.getText().toString());
        params.put("food_rating",edt_food_rating.getText().toString());

        client.post(Config.url_addpurevegfood,params,new JsonHttpResponseHandler() {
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
                        uploadBitmap1(bitmap, response.getInt("lastinsertedid"));
//                        Toast.makeText(AddFoodActivity.this, "Food added succesfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(AddFoodActivity.this,MyFoodActivity.class));
//                        finish();
                    }
                    else
                    {
                        Toast.makeText(AddFoodActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddFoodActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void uploadBitmap1(final Bitmap bitmap,final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addpurevegfoodimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        startActivity(new Intent(AddFoodActivity.this,HomePage.class));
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
        return byteArrayOutputStream.toByteArray();
    }

    private void addNonVeg() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("category_type",asd);
        Toast.makeText(this, ""+asd, Toast.LENGTH_SHORT).show();
        params.put("restaurant_name",restaurant_name);
        params.put("food_weight",edt_food_weight.getText().toString());
        params.put("food_name",edt_food_name.getText().toString());
        params.put("food_description",edt_food_description.getText().toString());
        params.put("food_price",edt_food_price.getText().toString());
        params.put("food_time_delivery",edt_food_time_delivery.getText().toString());
        params.put("food_rating",edt_food_rating.getText().toString());

        client.post(Config.url_addnonvegfood,params,new JsonHttpResponseHandler() {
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
                        uploadBitmap2(bitmap, response.getInt("lastinsertedid"));
//                        Toast.makeText(AddFoodActivity.this, "Food added succesfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(AddFoodActivity.this,MyFoodActivity.class));
//                        finish();
                    }
                    else
                    {
                        Toast.makeText(AddFoodActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddFoodActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void uploadBitmap2(final Bitmap bitmap,final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addnonvegfoodimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        startActivity(new Intent(AddFoodActivity.this,HomePage.class));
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
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable2(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);

    }


    public byte[] getFileDataFromDrawable2(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }



    private void addSouthIndian() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("category_type",asd);
        Toast.makeText(this, ""+asd, Toast.LENGTH_SHORT).show();
        params.put("restaurant_name",restaurant_name);
        params.put("food_name",edt_food_name.getText().toString());
        params.put("food_weight",edt_food_weight.getText().toString());
        params.put("food_description",edt_food_description.getText().toString());
        params.put("food_price",edt_food_price.getText().toString());
        params.put("food_time_delivery",edt_food_time_delivery.getText().toString());
        params.put("food_rating",edt_food_rating.getText().toString());

        client.post(Config.url_addsouthindinafood,params,new JsonHttpResponseHandler() {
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
                        uploadBitmap3(bitmap, response.getInt("lastinsertedid"));
//                        Toast.makeText(AddFoodActivity.this, "Food added succesfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(AddFoodActivity.this,MyFoodActivity.class));
//                        finish();
                    }
                    else
                    {
                        Toast.makeText(AddFoodActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddFoodActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void uploadBitmap3(final Bitmap bitmap,final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addsouthindianfoodimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        startActivity(new Intent(AddFoodActivity.this,HomePage.class));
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
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable3(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);

    }


    public byte[] getFileDataFromDrawable3(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }






    private void addFastFood() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("category_type",asd);
        Toast.makeText(this, ""+asd, Toast.LENGTH_SHORT).show();
        params.put("restaurant_name",restaurant_name);
        params.put("food_weight",edt_food_weight.getText().toString());
        params.put("food_name",edt_food_name.getText().toString());
        params.put("food_description",edt_food_description.getText().toString());
        params.put("food_price",edt_food_price.getText().toString());
        params.put("food_time_delivery",edt_food_time_delivery.getText().toString());
        params.put("food_rating",edt_food_rating.getText().toString());

        client.post(Config.url_addfastfood,params,new JsonHttpResponseHandler() {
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
                        uploadBitmap4(bitmap, response.getInt("lastinsertedid"));
//                        Toast.makeText(AddFoodActivity.this, "Food added succesfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(AddFoodActivity.this,MyFoodActivity.class));
//                        finish();
                    }
                    else
                    {
                        Toast.makeText(AddFoodActivity.this, "Server Problem", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddFoodActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void uploadBitmap4(final Bitmap bitmap,final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addfastfoodimage,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        startActivity(new Intent(AddFoodActivity.this,HomePage.class));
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
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable4(bitmap)));
                return params;
            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);

    }


    public byte[] getFileDataFromDrawable4(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
    //
//    private void uploadBitmap2(final Bitmap bitmap,final int lastinsertedid2) {
//        //getting the tag from the edittext
//        //our custom volley request
//        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addnonvegfoodimage,
//                new Response.Listener<NetworkResponse>() {
//                    @Override
//                    public void onResponse(NetworkResponse response) {
//                        try {
//                            JSONObject obj = new JSONObject(new String(response.data));
//                            Toast.makeText(AddFoodActivity.this,"Food Added Successful",Toast.LENGTH_SHORT).show();
//                            startActivity(new Intent(AddFoodActivity.this, MyFoodActivity.class));
//                            finish();
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
//                    }
//                }) {
//            @Override
//            protected Map<String, String> getParams() throws AuthFailureError {
//                Map<String, String> params = new HashMap<>();
//                params.put("tags",""+ lastinsertedid2);
//                return params;
//            }
//
//            /*
//             * Here we are passing image by renaming it with a unique name
//             * */
//            @Override
//            protected Map<String, DataPart> getByteData() {
//                Map<String, DataPart> params = new HashMap<>();
//                long imagename = System.currentTimeMillis();
//                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
//                return params;
//            }
//        };
//
//        //adding the request to volley
//        Volley.newRequestQueue(this).add(volleyMultipartRequest);
//
//    }
//
//    private void uploadBitmap3(final Bitmap bitmap,final int lastinsertedid3) {
//        //getting the tag from the edittext
//        //our custom volley request
//        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addsouthindianfoodimage,
//                new Response.Listener<NetworkResponse>() {
//                    @Override
//                    public void onResponse(NetworkResponse response) {
//                        try {
//                            JSONObject obj = new JSONObject(new String(response.data));
//                            Toast.makeText(AddFoodActivity.this,"Food Added Successful",Toast.LENGTH_SHORT).show();
//                            startActivity(new Intent(AddFoodActivity.this, MyFoodActivity.class));
//                            finish();
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
//                    }
//                }) {
//            @Override
//            protected Map<String, String> getParams() throws AuthFailureError {
//                Map<String, String> params = new HashMap<>();
//                params.put("tags",""+ lastinsertedid3);
//                return params;
//            }
//
//            /*
//             * Here we are passing image by renaming it with a unique name
//             * */
//            @Override
//            protected Map<String, DataPart> getByteData() {
//                Map<String, DataPart> params = new HashMap<>();
//                long imagename = System.currentTimeMillis();
//                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
//                return params;
//            }
//        };
//
//        //adding the request to volley
//        Volley.newRequestQueue(this).add(volleyMultipartRequest);
//
//    }
//
//    private void uploadBitmap4(final Bitmap bitmap,final int lastinsertedid4) {
//        //getting the tag from the edittext
//        //our custom volley request
//        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, Config.url_addfastfoodimage,
//                new Response.Listener<NetworkResponse>() {
//                    @Override
//                    public void onResponse(NetworkResponse response) {
//                        try {
//                            JSONObject obj = new JSONObject(new String(response.data));
//                            Toast.makeText(AddFoodActivity.this,"Food Added Successful",Toast.LENGTH_SHORT).show();
//                            startActivity(new Intent(AddFoodActivity.this, MyFoodActivity.class));
//                            finish();
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
//                    }
//                }) {
//            @Override
//            protected Map<String, String> getParams() throws AuthFailureError {
//                Map<String, String> params = new HashMap<>();
//                params.put("tags",""+ lastinsertedid4);
//                return params;
//            }
//
//            /*
//             * Here we are passing image by renaming it with a unique name
//             * */
//            @Override
//            protected Map<String, DataPart> getByteData() {
//                Map<String, DataPart> params = new HashMap<>();
//                long imagename = System.currentTimeMillis();
//                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable(bitmap)));
//                return params;
//            }
//        };
//
//        //adding the request to volley
//        Volley.newRequestQueue(this).add(volleyMultipartRequest);
//
//    }



//    private void addFood() {
//
//        AsyncHttpClient client = new AsyncHttpClient();
//        RequestParams params = new RequestParams();
//        params.put("category_type",spinner_category_type.getSelectedItem());
//        params.put("food_name",edt_food_name.getText().toString());
//        params.put("food_description",edt_food_description.getText().toString());
//        params.put("food_price",edt_food_price.getText().toString());
//        params.put("food_time_delivery",edt_food_time_delivery.getText().toString());
//        params.put("food_rating",edt_food_rating.getText().toString());
//
//        client.post(Config.url_add_restaurant,params,new JsonHttpResponseHandler() {
//            @Override
//            public void onStart() {
//                progress.setVisibility(View.VISIBLE);
//                super.onStart();
//            }
//
//            @Override
//            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
//                progress.setVisibility(View.GONE);
//                try {
//                    String category_type = response.getString("success");
//
//                    if (category_type.equals("1"))
//                    {
//                        Toast.makeText(AddFoodActivity.this, "Food Added Succesfully", Toast.LENGTH_SHORT).show();
//                        startActivity(new Intent(AddFoodActivity.this,MyFoodActivity.class));
//                        finish();
//                    }
//                    else
//                    {
//                        Toast.makeText(AddFoodActivity.this, "Already Food Added", Toast.LENGTH_SHORT).show();
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//            }
//
//            @Override
//            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
//                Toast.makeText(AddFoodActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(AddFoodActivity.this, HomePage.class));
        finish();
    }
}
