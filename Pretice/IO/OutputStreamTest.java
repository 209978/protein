package Pretice.IO;

import java.io.*;

public class OutputStreamTest {
    /**
     * 字符输出转化流
     * OutputStreamWriter outputStreamWriter=new OutputStreamWriter(OutputStream os);把原始的字节输出流按照默认的字符集输出
     * OutputStreamWriter outputStreamWriter=new OutputStreamWriter(OutputStream os,String s);
     * <p>
     * 字符输入转化流
     * InputStreamReader inputStreamReader1=new InputStreamReader(new FileInputStream("abc.txt"));
     * InputStreamReader inputStreamReader2=new InputStreamReader(new FileInputStream("abc.txt"),"GBK");
     */
    public static void main(String[] args) {
        //字符输出流
        //menthol();
        //字符输入流
        try (
                InputStreamReader inputStreamReader1 = new InputStreamReader(new FileInputStream("abc.txt"));
                //InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream("abc.txt"), "GBK");//默认是TUF-8所以有乱码
        ) {
//            int l;
//            while ((l=inputStreamReader1.read())!=-1){
//                System.out.print((char) l);
//            }

          // 注意一下是错的这个没这个方法，是char啊
//            byte[]bytes=new byte[1024];
//            int len;
//            while ((len=inputStreamReader1.read(bytes))!=-1){
//                System.out.println(new String(bytes,0,len));
//            }
            char[]chars=new char[1024];
            int len;
            while ((len=inputStreamReader1.read(chars))!=-1){
                System.out.println(new String(chars,0,len));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void menthol() {
        try (//创建字符输出转化流对象
             OutputStreamWriter outputStreamWriter1 = new OutputStreamWriter(new FileOutputStream("abc.txt", true));
             OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream("abc.txt", true), "GBK");//因为 outputStreamWriter2为“GBK“所以会有乱码
        ) {
            //写数据
            outputStreamWriter1.write("我爱打cs");
            outputStreamWriter2.write("我爱打瓦");
            outputStreamWriter1.flush();
            outputStreamWriter2.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
