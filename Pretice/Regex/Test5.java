package Pretice.Regex;

import java.util.Arrays;

public class Test5 {
    public static void main(String[] args) {
        //将特定内容进行替换
        String s1="aaaaa111aaaaa";
        String s=s1.replace("1","@");
        System.out.println(s);
        System.out.println("---------------");
        String s2="1王肖然12345贾哲666666毛小草222222蛋白质1";
        String news=s2.replaceAll("\\w+","*");
        String news2=s2.replaceAll("\\W","*");
        System.out.println(news);
        System.out.println(news2);
        System.out.println("----------------");
        String []names=s2.split("\\w+");
        String []names2=s2.split("\\W+");
        System.out.println(Arrays.toString(names));
        System.out.println(Arrays.toString(names2));
    }
}
