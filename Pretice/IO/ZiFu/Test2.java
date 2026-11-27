package Pretice.IO.ZiFu;

import java.io.FileWriter;
import java.io.IOException;

/**
 * 四中构造方法
 *File file
 * File file,true
 * String path
 * String path,true
 * 如果不存在会创建一个新的，类比字节输出流
 * 注意要想写东西到里面去，必须要flush一下，不然吧会，close方法是先flush再关闭流，所以可以，try-with-resour(自动关闭流)自动关闭流所以也可以
 *
 * 往里面写数据有5种方法
 */
public class Test2 {
    public static void main(String[] args) throws IOException {
//        try (FileWriter fw = new FileWriter("a.txt", true)) {
//            fw.write("我爱打cs");
//        }catch (Exception e){
//            e.printStackTrace();
//        }
        FileWriter fw = new FileWriter("a.txt", true);
        //写一个字符串
        //fw.write(System.lineSeparator());
        //fw.write("\r\n");
        fw.write("我爱打cs");
        fw.write("\r\n");
        fw.flush();
//        fw.close();
        //void write(int c) 写一字符
        fw.write((char)97);
        fw.write("\r\n");
        fw.flush();
        //void write(String s,int off,int len)   写字符串的一部分
        String s="我喜欢打瓦洛兰特";
        fw.write(s,1,s.length()-1);
        fw.write("\r\n");
        fw.flush();
        //void write(char[]char)写一个字符数组
        char[] chars={'我','爱','看','动'};
        fw.write(chars);
        fw.write("\r\n");
        fw.flush();
        //void write(char[] char,int off,int len)
        fw.write(chars,0,1);
        fw.write("\r\n");
        fw.flush();
        fw.close();
    }
}
