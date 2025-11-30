package com.apextoyscn.gddrone.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;

/**
 * Created by admin on 18/4/3.
 */

public class NetUtil {
    public static boolean isNetworkAvailable(Context ctx) {
        try {
            ConnectivityManager cm = (ConnectivityManager) ctx
                    .getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo info = cm.getActiveNetworkInfo();
            WifiManager wm = (WifiManager) ctx
                    .getSystemService(Context.WIFI_SERVICE);
            if (wm.isWifiEnabled()) {
                return true;
            } else {
                boolean check = (info != null && info.isConnected());
                return check;
            }
        } catch (Exception e) {
            return false;
        }
    }

}
