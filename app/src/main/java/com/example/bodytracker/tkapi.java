package com.example.bodytracker;

import android.util.Log;

import static android.content.ContentValues.TAG;

/**
 * Created by intellifai on 18-8-7.
 */

public  class tkapi {
    static {
        Log.d(TAG, "before loadlibrary");
        System.loadLibrary("tracker");
        Log.d(TAG,"after loadlibrary");
    }

    public void a() {
        System.out.println();
    }

    public native int[] tracker( byte[] yuv420p, int width, int height,
                                        boolean draw_init,int x,int y,int w,int h);



}

