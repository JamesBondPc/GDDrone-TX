package cn.goodrone.cameraboardlib.net;

import android.util.Log;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

import cn.goodrone.cameraboardlib.utils.ELog;


public class MainSocket extends Socket {
	
	private static String TAG = "MainSocket";
	private static MainSocket mMainSocket;
	public static boolean isVerify = false;

	private MainSocket() {
		super();
	}
	
	
	public static MainSocket getInstance(){
		if(mMainSocket == null){
			mMainSocket = new MainSocket();
		}
		return mMainSocket;
	}
	
	public static void closeMain() throws IOException{
		if(mMainSocket != null){
				ELog.i(TAG, "主动关闭connect...");
				if(mMainSocket!=null){
					mMainSocket.close();
					isVerify = false;
				}
			mMainSocket = null;
		}
	}

	public static synchronized void sendDate(final byte[] data) {
		try {
			DataOutputStream outData = new DataOutputStream(getInstance().getOutputStream());
			outData.write(data);
			outData.flush();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			Log.i(TAG,"sendDate err");
			e.printStackTrace();
		}
	}

	@Override
	public synchronized void close() throws IOException {
		ELog.i(TAG, "connect被关闭了...");
		super.close();
	}
}
