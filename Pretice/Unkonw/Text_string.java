package Pretice.Unkonw;

import java.util.Arrays;

public class Text_string {
    public static void main(String[] args) {
//        String s1="abc";
//        String s2="abd";
//        String s3="aaa";
//        String s4="abc";
//        System.out.println(s1.compareTo(s2));//s1<s2,d>c故为-1
//        System.out.println(s1.compareTo(s3));//s1>s3故为1
//        System.out.println(s1.compareTo(s4));//s1
//        System.out.println("aaaaa".compareTo(s1));
//        String s="0123456789毛小草爱道观";
//        System.out.println(s.substring(2));
//        System.out.println(s.substring(2,4));
//        String ss="0123A56789";
//        System.out.println(ss.indexOf("A"));//找到了A故输出A所在的位置
//        System.out.println(ss.indexOf("4"));//没找到4故输出-1
//        System.out.println(ss.indexOf("A567"));
        String str1 = "abcd";
        String str2="sdut";
        System.out.println(str1.compareTo(str2)>0);
        System.out.println("------------------");
        String str = "    abcd123";
        str.toUpperCase();
        str.trim();//去掉字符串最前面的及最后面的空格，但是不能去掉中间的
        System.out.println(str);
        System.out.println("-----------------");
//        Arrays.sort(数组)：给数组排序
//        Arrays.toString(数组)：把数组转成字符串打印
//        Arrays.equals(数组1,数组2)：比较两个数组内容是否一样
//        Arrays.fill(数组, 值)：给数组全部填充同一个值
        int[] arr={11,77,52,69,91,78};
        Arrays.sort(arr);
        for (int temp:arr){
            System.out.println(temp);
        }
        System.out.println(Arrays.toString(arr));
        Arrays.fill(arr,69);
        System.out.println(Arrays.toString(arr));
        System.out.println("--------------");
        String s="渠志轩是超级无敌大刷个";
        char []e=s.toCharArray();
        for (char c:e){
            System.out.println(c);
        }
        System.out.println("--------------");
        String x="霍威豪是gay";
        System.out.println(x.substring(2));
        System.out.println(x.substring(2,3));
//        Scanner in =new Scanner(System.in);
//        String sc=in.nextLine();
//        String[]test=sc.split("cd");
//        String a=test[0];
//        String b=test[1];
//        System.out.println(a);
//        System.out.println(b);
    }
}
