package Pretice.IO.ZiJie;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * try-with-resource
 * 会自动释放IO流,前提是必须为AUTO的字类
 */
public class Test8 {
    public static void main(String[] args) {
        try (FileInputStream fileInputStream = new FileInputStream("C:\\Users\\20997\\Pictures\\Screenshots\\屏幕截图 2026-02-01 194034.png");
             FileOutputStream fileOutputStream = new FileOutputStream("LX.jpeg");
        ) {
            byte[]bytes=fileInputStream.readAllBytes();
            fileOutputStream.write(bytes);
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}