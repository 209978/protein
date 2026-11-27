package Pretice.IO.ZiJie;

import java.io.FileInputStream;
import java.io.IOException;

public class Test3 {
    public static void main(String[] args) throws IOException {
        //创建一个字节输入流对象
        FileInputStream fileInputStream=new FileInputStream("abc.txt");
        //创建一个字节数组，长度为每次多读的字节
        byte[] bytes=new byte[3];//代表每次读3个字节
        fileInputStream.read(bytes);
        System.out.println(new String(bytes));
        fileInputStream.read(bytes);
        System.out.println(new String(bytes));
        fileInputStream.read(bytes);
        System.out.println(new String(bytes));
        fileInputStream.read(bytes);
        System.out.println(new String(bytes));
        //等到最后读完了但是bytes里面的内容不变
        //这个原理是读入后填原来的数据，如果最后只有两个，那么只会把前两个数据替换，后边的数据不变
        //有解决方案，就是用长度len
//        int len=fileInputStream.read(bytes);
//        System.out.println(new String(bytes,0,len));
//        while (fileInputStream.read()!=-1){
//            System.out.println(new String(bytes));
//        }
        fileInputStream.close();
    }
}
