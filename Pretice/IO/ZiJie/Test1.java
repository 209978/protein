package Pretice.IO.ZiJie;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
//注意IO流只往前，不会回到开头，要重写再建立新流
/*
     编码String:
     byte[] getBytes默认编码
     byte[] getBytes(String charsetName)指定字符集编码

     解码
     String s==new String(字节数组)用平台默认的字符集进行解码
     String s==new String(字节数组,"String charsetName")指定字符集编码进行解码
      */
public class Test1 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        String s="abc你好";
        byte[] bytes = s.getBytes();//将s用平台默认的字符集变成字节存到字节数组里面,默认是UTF-8,UTF-8中文占3个字符
        System.out.println(Arrays.toString(bytes));
        byte[] bytes1 = s.getBytes("GBK");//按照指定的字符集进行编码GBK中文占2个字符
        System.out.println(Arrays.toString(bytes1));
        String ss=new String(bytes);
        System.out.println(ss);
        String s1=new String(bytes1);
        System.out.println(s1);//会出现乱码因为bytes1是由GBK字符集来写的但是默认为UTF-8
        String s2=new String(bytes,"GBK");
        System.out.println(s2);//依旧乱码
        String s3=new String(bytes1,"GBK");
        System.out.println(s3);//GBK解码GBK编码故没有乱码
        String s4=new String(bytes,"UTF-8");
        System.out.println(s4);
    }
}
