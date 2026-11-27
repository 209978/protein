package Pretice.IO.ZiJie;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
//注意IO流只往前，不会回到开头，要重写再建立新流
//创建两个对象指向同一个文件,互不影响

public class Test4 {
    public static void main(String[] args)throws IOException {
        //问什么要用File因为File才有length
        File file=new File("abc.txt");
        FileInputStream fileInputStream=new FileInputStream(file);
        int len=(int)file.length();//返回的为long类型,这里要强转
        byte[]bytes=new byte[len];
        fileInputStream.read(bytes);
        System.out.println(new String(bytes,0,len));
        fileInputStream.close();
        //还有一个方法直接读入全部存到一个数组里面
        File file1=new File("abc.txt");
        FileInputStream fileInputStream1=new FileInputStream(file1);
        byte[]bytes1=fileInputStream1.readAllBytes();
        System.out.println("---------------------");
        System.out.println(new String(bytes1));
        fileInputStream1.close();
    }
}
