package com.apextoyscn.gddrone.common.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/**
 * Created by admin on 18/4/3.
 */

public class AppInfoUtil {
    public static String getAppVersionName(Context context) {

        String versionName = null;

        try {
            // ---get the package info---

            PackageManager pm = context.getPackageManager();
            PackageInfo pi = pm.getPackageInfo(context.getPackageName(), 0);
            versionName = pi.versionName;

            if (versionName == null || versionName.length() <= 0) {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return versionName;

    }
}
