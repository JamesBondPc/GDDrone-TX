package cn.goodrone.cameraboardlib.callback;

/**
 * Created by admin on 17/6/1.
 */

public interface ConnectStateChangedCallback {
    //void connectStateChanged(boolean isConnected);
    void tcpConnectSuccess();
    void tcpDisconnected();
}
