package cn.goodrone.cameraboardlib.callback;

import android.graphics.Bitmap;

/**
 * Created by admin on 17/5/29.
 */

public interface CameraBoardCallback {

//    void connectStateChanged(boolean isConnected);
    void tcpConnectSuccess();

    void disconnect();

    void videoData(Bitmap bitmap);

    void wifiChannelChanged(String channelStr);

    void videoSizeChanged(String videoSizeStr);

    void nv21VideoData(byte[] videoData, boolean isKeyFrame,boolean is720P);

    void yuvVideoData(byte[] nv21Data, byte[] yuv420pData);

    void flightStatus(byte[] flightStatus);

}
