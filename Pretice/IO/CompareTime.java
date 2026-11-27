package Pretice.IO;

import java.io.*;

public class CompareTime {
    /*
    比较各种IO流的效率
    //"C:\Users\20997\Videos\屏幕录制\屏幕录制 2026-07-18 164405.mp4"
    基本流一次读一个字节
    基本流一次读一个字节数组
    缓冲流一次读一个字节
    缓冲流一次读一个字节数组
     */

    public static void main(String[] args) {
        long l = System.currentTimeMillis();
        //menth1();//太慢了不想等了
        //menth2();//2345
        //menth3();//1814
        //menth4();//417
        long l1 = System.currentTimeMillis();
        System.out.println(l1 - l);
    }

    private static void menth4() {
        try (
                FileInputStream fileInputStream = new FileInputStream("C:\\Users\\20997\\Videos\\屏幕录制\\屏幕录制 2026-07-18 164405.mp4");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                FileOutputStream fileOutputStream = new FileOutputStream("copy.mp4");
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream)
        ) {
            int len;
            byte[] bytes = new byte[1024];
            while ((len = bufferedInputStream.read(bytes)) != -1) {
                bufferedOutputStream.write(bytes, 0, len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void menth3() {
        try (
                FileInputStream fileInputStream = new FileInputStream("C:\\Users\\20997\\Videos\\屏幕录制\\屏幕录制 2026-07-18 164405.mp4");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                FileOutputStream fileOutputStream = new FileOutputStream("copy.mp4");
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream)
        ) {
            int len;
            while ((len = bufferedInputStream.read()) != -1) {
                bufferedOutputStream.write(len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void menth2() {
        try (FileInputStream fileInputStream = new FileInputStream("C:\\Users\\20997\\Videos\\屏幕录制\\屏幕录制 2026-07-18 164405.mp4");
             FileOutputStream fileOutputStream = new FileOutputStream("copy.mp4");
        ) {
            int len;
            byte[] bytes = new byte[1024];
            while ((len = fileInputStream.read(bytes)) != -1) {
                fileOutputStream.write(bytes, 0, len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void menth1() {
        try (FileInputStream fileInputStream = new FileInputStream("C:\\Users\\20997\\Videos\\屏幕录制\\屏幕录制 2026-07-18 164405.mp4");
             FileOutputStream fileOutputStream = new FileOutputStream("copy.mp4");
        ) {
            int l;
            while ((l = fileInputStream.read()) != -1) {
                fileOutputStream.write(l);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
