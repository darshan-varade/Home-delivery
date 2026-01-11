package com.niksample.smarthomedelivery.Comman;

import android.graphics.Bitmap;

import com.squareup.picasso.RequestCreator;

public class BitmapHelper {

    private Bitmap bitmap = null;
    private static final BitmapHelper instance = new BitmapHelper();

    public BitmapHelper() {
    }

    public static BitmapHelper getInstance() {
        return instance;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public void setBitmap(RequestCreator bitmap) {
    }
}
