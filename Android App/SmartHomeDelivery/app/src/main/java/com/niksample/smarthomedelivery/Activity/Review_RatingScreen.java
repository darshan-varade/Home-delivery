package com.niksample.smarthomedelivery.Activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.niksample.smarthomedelivery.Comman.Config;
import com.niksample.smarthomedelivery.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class Review_RatingScreen extends AppCompatActivity {

    RatingBar your_rating;
    TextView txt_print_your_rating;
    EditText edt_your_review;
    Button btn_submit_review;

    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review__rating_screen);

        setTitle("Review and Rating");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        your_rating = findViewById(R.id.rating_your_rating);
        txt_print_your_rating = findViewById(R.id.txt_print_given_star);
        edt_your_review = findViewById(R.id.edt_review);
        btn_submit_review = findViewById(R.id.btn_submit_review);
        progress = findViewById(R.id.progress);

        your_rating.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
            @Override
            public void onRatingChanged(RatingBar ratingBar, float v, boolean b) {

                txt_print_your_rating.setText("" +your_rating.getRating());
            }
        });

        btn_submit_review.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (your_rating.getRating() == 0.0)
                {
                    Toast.makeText(Review_RatingScreen.this, "Give your Rating", Toast.LENGTH_SHORT).show();
                }
                else if (edt_your_review.getText().toString().isEmpty())
                {
                 edt_your_review.setError("Enter your Review");
                }
                else
                {
                    addreviewandrating();
                }
            }
        });
    }

    private void addreviewandrating()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("username",preferences.getString("username",""));
        params.put("user_rating",your_rating.getRating());
        params.put("user_review",edt_your_review.getText().toString());

        client.post(Config.url_review_feedback, params,new JsonHttpResponseHandler()
        {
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
                        AlertDialog.Builder ad = new AlertDialog.Builder(Review_RatingScreen.this);
                        ad.setTitle("Rating");
                        ad.setMessage("Thank You Your Rating and Review about Dish");
                        ad.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                onBackPressed();
                            }
                        }).create().show();
                    }
                    else
                    {
                        Toast.makeText(Review_RatingScreen.this, "Already Review and Feedback Added", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(Review_RatingScreen.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed()
    {
     startActivity(new Intent(Review_RatingScreen.this,HomePage.class));
     finish();
    }
}
