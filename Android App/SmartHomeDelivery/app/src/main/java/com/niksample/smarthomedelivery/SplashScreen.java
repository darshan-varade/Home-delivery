package com.niksample.smarthomedelivery;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.single.PermissionListener;

public class SplashScreen extends AppCompatActivity {

    ImageView img_logo;
    TextView txt_title;

    Animation lefttoright;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

//        if (ContextCompat.checkSelfPermission(SplashScreen.this,Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED)
//        {
//            startActivity(new Intent(SplashScreen.this,LoginScreen.class));
//            finish();
//            return;
//        }

//        Dexter.withActivity(SplashScreen.this)
//                .withPermission(Manifest.permission.ACCESS_FINE_LOCATION)
//                .withListener(new PermissionListener() {
//                    @Override
//                    public void onPermissionGranted(PermissionGrantedResponse response) {
//
//                        startActivity(new Intent(SplashScreen.this,MapsActivity.class));
//                        finish();
//
//                    }
//
//                    @Override
//                    public void onPermissionDenied(PermissionDeniedResponse response) {
//                        if (response.isPermanentlyDenied())
//                        {
//                            AlertDialog.Builder ad = new AlertDialog.Builder(SplashScreen.this);
//                            ad.setTitle("Permission Denied");
//                            ad.setMessage("Permission to access device location is permanently denied. you need to go to setting to allow the permission.");
//                            ad.setNegativeButton("Ok", new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialogInterface, int i) {
//                                    Intent intent = new Intent();
//                                    intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
//                                    intent.setData(Uri.fromParts("package",getPackageName(),null));
//                                }
//                            }).create().show();
//                        }
//                        else
//                        {
//                            Toast.makeText(SplashScreen.this, "Permission Denied", Toast.LENGTH_SHORT).show();
//                        }
//                    }
//
//                    @Override
//                    public void onPermissionRationaleShouldBeShown(PermissionRequest permission, PermissionToken token) {
//                        token.continuePermissionRequest();
//                    }
//                }).check();

        img_logo = findViewById(R.id.img_logo);
        txt_title = findViewById(R.id.txt_title);

        lefttoright = AnimationUtils.loadAnimation(this,R.anim.lefttoright);
        img_logo.setAnimation(lefttoright);

        new Thread()
        {
            public void run()
            {
                try {
                    sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                finally {
                    startActivity(new Intent(SplashScreen.this,LoginScreen.class));
                    finish();
                }
            }
        }.start();
    }
}
