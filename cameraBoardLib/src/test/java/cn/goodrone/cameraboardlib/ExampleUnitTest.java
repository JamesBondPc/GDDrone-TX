package cn.goodrone.cameraboardlib;

import android.util.Log;

import org.junit.Test;

import cn.goodrone.cameraboardlib.utils.FormatTransfer;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    public final static String TAG = "Test";
    @Test
    public void addition_isCorrect() throws Exception {
        assertEquals(4, 2 + 2);
    }

    @Test
    public void testFormatTransfer(){
        long input = 0x11223344l;
        byte[] outbytes = new byte[4];
        FormatTransfer.longToByte_LH(input,outbytes,0);
        System.out.println("outbytes:");
        for(int i=0;i<4;i++){
            System.out.printf("%x ",outbytes[i]);
        }
        long out=FormatTransfer.byteToLong_HL(outbytes,0);
        System.out.printf("%ld",0x112233L);
    }
}