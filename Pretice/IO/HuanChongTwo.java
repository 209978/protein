package Pretice.IO;

import java.io.*;

public class HuanChongTwo {
    /*
    类比字节缓冲流
     */
    public static void main(String[] args) {
        //输入流
        menth1();
        //输出流
        //menth2();
    }

    private static void menth2() {
        try (
                FileWriter fileWriter=new FileWriter("abc.txt",true);
                BufferedWriter bufferedWriter=new BufferedWriter(fileWriter);
                )
        {
            //一次写一个字符
            bufferedWriter.write((char)97);
//            bufferedWriter.write("\r\n");
            bufferedWriter.newLine();//代替换行
            bufferedWriter.flush();
            //一次写一个字符串
            bufferedWriter.write("我爱打游戏");
            bufferedWriter.write("\r\n");
            bufferedWriter.flush();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private static void menth1() {
        try (
                //创建字符输入流
                FileReader fileReader=new FileReader("abc.txt");
                BufferedReader bufferedReader=new BufferedReader(fileReader)
        ){
            int f;
            while ((f=fileReader.read())!=-1){
                System.out.print((char) f);
            }
//            System.out.println(bufferedReader.readLine());//每次读一行,而且是null
//            String line;
//            while ((line=bufferedReader.readLine())!=null){
//                System.out.println(line);
//            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
