package Pretice.IO.File;

import java.io.File;
import java.io.IOException;

public class Test1 {
    public static void main(String[] args) throws IOException {
        File f=new File("abc.txt");
        System.out.println(f.createNewFile());//创建一个新的文件，返回类型为boolean，若没有则创建并返回true，有创建失败返回false
        System.out.println(f.length());
        //mkdir()只能创建最后一级的文件eg：aaa\\bbb\\ccc指向的为ccc，若想创建ccc，前提是aaa\\bbb必须存在
//        File file=new File("aaa\\bbb\\ccc");//file指向ccc但是aaa\\ccc这文件不存在，所以false
//        System.out.println(file.mkdir());
        File file=new File("aaa\\bbb\\ccc");
        //mkdirs()创建多级文件夹
        System.out.println(file.mkdirs());
        //delete删除文件  空文件夹
        //要注意啊，这个删除文件不走回收站，一定要慎用
        //如果是文件的话可以直接删掉，但是要是文件夹必须为空
        System.out.println(file.delete());//file指向的为ccc，所以给ccc删除了
    }
}
