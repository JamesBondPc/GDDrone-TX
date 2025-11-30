package com.apextoyscn.gddrone.common.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;

/**
 * Created by admin on 18/4/3.
 */

public class  BitmapUtil {
    public static Bitmap downBitmapSize(Bitmap bitmap, float downRate){
        Matrix matrix=new Matrix();
        matrix.postScale(downRate,downRate);
        return  Bitmap.createBitmap(bitmap,0,0,bitmap.getWidth(),bitmap.getHeight(),matrix,true);
    }

}
