package Pretice.IO.ZiJie;

import java.io.FileInputStream;
import java.io.IOException;
/*
     read()读取一个字符，并且为指针,每读取一次就往后挪动一次,到头了会返回-1
 */
public class Test2 {
    public static void main(String[] args) throws IOException {
        //创建字节输入流
        //public    FileInputStream(String pathname);
        //public    FileInputStream(File file)
        FileInputStream fileInputStream=new FileInputStream("abc.txt");
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
//        System.out.println(fileInputStream.read());
        while (fileInputStream.read()!=-1){
            System.out.println(fileInputStream.read());
        }
        System.out.println(fileInputStream.read());//到头了为-1
        fileInputStream.close();
    }
}
