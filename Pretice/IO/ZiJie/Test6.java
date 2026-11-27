package Pretice.IO.ZiJie;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test6 {
    public static void main(String[] args) throws IOException {
        FileInputStream input=new FileInputStream("C:\\Users\\20997\\Pictures\\Screenshots\\屏幕截图 2026-02-20 202427.png");
        //FileInputStream input=new FileInputStream("C:\\Users\\20997\\Pictures\\A9E39ED767C0972D8DE22082553D269B.jpg");
        FileOutputStream output=new FileOutputStream("LX.jpeg");
        //一次只复制一个字节，比较慢
//        int by=-1;
//        while ((by=input.read())!=-1){
//            output.write(by);
//        }
        //一次复制一个字节数组
//        byte[] bytes=new byte[1024];
//        int len;
//        while ((len=input.read(bytes))!=-1){
//            output.write(bytes,0,len);
//        }
        //一次全部复制呢
        byte[]bytes=input.readAllBytes();
        output.write(bytes);
        input.close();
        output.close();
    }
}
