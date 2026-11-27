package Pretice.IO.ZiFu;

import java.io.File;
import java.io.FileReader;

public class Test1 {
    public static void main(String[] args) {
//        File file=new File("a.txt");
//        FileReader fileReader=new FileReader(file);
//        输入流如果文件不存在会报错
        //字符输入流
        //(menth();
        try (FileReader fileReader=new FileReader("a.txt")){
            char[] c=new char[1024];
            int len;
            while ((len=fileReader.read(c))!=-1){
                System.out.println(new String(c,0,len));//从0开始往后读len个
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void menth() {
        try (FileReader fileReader = new FileReader("a.txt")) {
            int fr;//记录每次读到的字符数据
            while ((fr=fileReader.read())!=-1){
                System.out.print((char) fr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
