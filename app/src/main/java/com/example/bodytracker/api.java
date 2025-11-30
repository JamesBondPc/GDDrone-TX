package com.example.bodytracker;

import android.util.Log;
import static android.content.ContentValues.TAG;

/**
 * Created by intellifai on 18-8-4.
 */

public class api {
//    static {
//        Log.d(TAG, "before loadlibrary");
//        System.loadLibrary("tracker");
//        Log.d(TAG,"after loadlibrary");
//    }

    public void a() {
        System.out.println();
    }
    public static native int[] tracker( byte[] yuv420p, int width, int height, boolean draw_init);



}
