package cn.goodrone.cameraboardlib.utils;

import android.content.Context;
import android.net.wifi.WifiManager;

/**
 * Created by lidongxing on 2017/10/12.
 */

public class WiFiUtil {
    public static String getRouterIP(Context context) {
        WifiManager manager = (WifiManager) context.getSystemService(Context.WIFI_SERVICE);

        if(manager.getDhcpInfo()!=null) {
            return intToIp(manager.getDhcpInfo().serverAddress);
        }

        return "0.0.0.0";
    }

    private static String intToIp(int i) {
        return (i & 0xFF) + "." + ((i >> 8) & 0xFF) + "." + ((i >> 16) & 0xFF) + "."
                + ((i >> 24) & 0xFF);
    }
}
