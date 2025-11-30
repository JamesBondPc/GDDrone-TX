package cn.goodrone.cameraboardlib.callback;

public interface VideoListener {
	public static int NOTCPVIDEO = 0;
	public static int NOUDPVIDEO = 1;
	public void noVideoListener(int tag);
}
