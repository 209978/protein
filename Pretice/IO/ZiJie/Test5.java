package Pretice.IO.ZiJie;

import java.io.FileOutputStream;
import java.io.IOException;

/*
字节输出流如果指向的文件不存在会创建一个空的；
如果存在会吧里面的内容清空发
Window系统换行是\n  \r
 */
public class Test5 {
    public static void main(String[] args) throws IOException {
        FileOutputStream stream=new FileOutputStream("a.txt",true);//true代表不会清空，会保留
        stream.write(97);
        stream.write(97);
        stream.write(98);
        stream.write("\n".getBytes());
        byte[] bytes={99,100,101,102};
        byte[] bytes1={49,50,51,52,53,54};
        stream.write(bytes);
        stream.write("\n".getBytes());
        stream.write(bytes1);
        stream.write("\n".getBytes());
        //stream.write(bytes,1,2);代表从btyes的1下标开始到3下标结束
        stream.write("我爱打游戏".getBytes());//这样可以简介的加入字符串
        stream.write("\n".getBytes());
        stream.close();
    }
}
