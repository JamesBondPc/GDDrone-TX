package com.apextoyscn.gddrone.common.utils;

/**
 * Created by admin on 18/1/22.
 */

public class TimeUtil {
    public static String getTimeStrFromSeconds(int num)
    {
        String result = "";
        int min = num / 60;
        int mod = num % 60;
        String sMin = "";
        String sMod = "";
        if (String.valueOf(min).length() == 1)
        {
            sMin = "0" + min;
        } else
        {
            sMin = "" + min;
        }
        if (String.valueOf(mod).length() == 1)
        {
            sMod = "0" + mod;
        } else
        {
            sMod = "" + mod;
        }
        result = sMin + " : " + sMod;
        return result;
    }

}
