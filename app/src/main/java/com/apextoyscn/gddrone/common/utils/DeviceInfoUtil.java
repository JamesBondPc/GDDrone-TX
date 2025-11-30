package com.apextoyscn.gddrone.common.utils;

import android.content.Context;
import android.util.DisplayMetrics;

/**
 * Created by admin on 18/4/3.
 */

public class DeviceInfoUtil {
    public static int getIdentifierNoR(String name, String resFolder,
                                       Context mContext) {

        int i = 0;
        i = mContext.getResources().getIdentifier(name, resFolder,
                mContext.getPackageName());
        return i;
    }


    public static int dip2px(Context context, float dpValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (dpValue * scale + 0.5f);
    }


    public static int px2dip(Context context, float pxValue) {
        final float scale = context.getResources().getDisplayMetrics().density;
        return (int) (pxValue / scale + 0.5f);
    }


    public static int getWidthPixels(Context context) {
        DisplayMetrics dm = new DisplayMetrics();
        dm = context.getResources().getDisplayMetrics();

        return dm.widthPixels;
    }

    public static int getHeightPixels(Context context) {
        DisplayMetrics dm = new DisplayMetrics();
        dm = context.getResources().getDisplayMetrics();

        return dm.heightPixels;
    }
}
