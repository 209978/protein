package Pretice.IO.File;

import java.io.File;

public class Test2 {
    public static void main(String[] args) {
        File f=new File("C:\\Users\\20997\\IdeaProjects\\java_text\\aaa");
        //listFiles获取当前目录下所有的一级文件到一个数组里面
        //包括隐藏文件夹
        File[] files = f.listFiles();
        for (File file:files){
            System.out.println(file.getName());
            System.out.println(file.length());
        }
    }
    public static void delete(File file){
        File[] files = file.listFiles();
        for (File f:files){
            if (f.isFile()){
                f.delete();
            }else {
                delete(f);
            }
        }
        file.delete();
    }
}
