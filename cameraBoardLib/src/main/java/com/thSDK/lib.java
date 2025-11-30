package com.thSDK;


import android.util.Log;
import android.view.Surface;


public class lib
{
    static  String tag = "thSDKLib";
    static
    {
        try
        {
            Log.e(tag,"load lib");
            System.loadLibrary("ffmpegutils");
        }
        catch (UnsatisfiedLinkError e)
        {
            Log.e(tag,"load error:"+e);
            System.out.println("library," + e.getMessage());
        }

    }

    public static native int jlocal_StartRec(String filename,int is720p);
    public static native int jlocal_Filter(String filename);
    public static native int jlocal_StopRec();
    public static native int jlocal_SnapShot(String filename,int is720p);
    public static native int jopengl_Resize(int w, int h);

    public static native int jopengl_Render();
    public static native int jopengl_SetVrMode(boolean isVrMode);
    public static native int jopenglInit(Surface surface,int width,int height);
    public static native int jvideo_decode_init(int type,int width,int height);
    public static native int jvideo_decode_frame(byte[]buf,int size);
    public static native int jvideo_decode_frame_with_nv21(byte[]input_data, int input_size,int key, byte[] nv21_out);
    public static native int jvideo_decode_frame_with_yuv(byte[]input_data, int input_size, byte[] nv21_out, byte[] yuv420p_out);
}

