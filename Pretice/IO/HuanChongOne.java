package Pretice.IO;

import java.io.*;

/**
 * 这个效率更高，速度更快
 * 这个相当于是一次1024*8,跟之前的byte[] bites=new byte[1024*8]一样的
 */
public class HuanChongOne {
    public static void main(String[] args) {
        //字节输入流
        input();
        //字节输出流
        output();
    }

    private static void output() {
        try (
                FileOutputStream fileOutputStream = new FileOutputStream("a.txt",true);
                BufferedOutputStream bufferedOutputStream=new BufferedOutputStream(fileOutputStream)
        ) {
            bufferedOutputStream.write("abc".getBytes());
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private static void input() {
        try(
                FileInputStream stream=new FileInputStream("a.txt");
        //创建字节缓冲流对象
                BufferedInputStream bis=new BufferedInputStream(stream)) {
            //一次只读一个字节数据
//         int bu;
//         while ((bu=bis.read())!=-1){
//             System.out.print((char) bu);//一个中文 UTF-8 占 3 个字节，拆开单独转 char 会出现问号 / 乱码。
//         }
            int len;
            byte[] bytes = new byte[1024];
            while ((len = bis.read(bytes)) != -1) {
                System.out.println(new String(bytes, 0, len));
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
