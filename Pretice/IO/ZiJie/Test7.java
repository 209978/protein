package Pretice.IO.ZiJie;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/*
try-catch
 */
public class Test7 {
    public static void main(String[] args) {
        try {
            //FileInputStream input=new FileInputStream("C:\\Users\\20997\\Pictures\\Screenshots\\屏幕截图 2026-02-20 202427.png");
            FileInputStream input=new FileInputStream("C:\\Users\\20997\\Pictures\\A9E39ED767C0972D8DE22082553D269B.jpg");
            FileOutputStream output=new FileOutputStream("LX.jpeg");
            //一次复制一个字节数组
            byte[] bytes=new byte[1024];
            int len;
            while ((len=input.read(bytes))!=-1){
                output.write(bytes,0,len);
            }

            input.close();
            output.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
