package Pretice.Regex;

public class Test1 {
    public static void main(String[] args) {
        System.out.println("a".matches("[abc]"));//[abc]只能匹配abc
        System.out.println("e".matches("[abc]"));//false
        System.out.println("d".matches("[^abc]"));//除了abc
        System.out.println("a".matches("[^abc]"));//false
        System.out.println("b".matches("[a-zA-Z]"));//a-z,A-Z
        System.out.println("2".matches("[^a-zA-Z]"));
        System.out.println("k".matches("[a-z&&[^bc]]"));//a-z但是没有bc
        System.out.println("b".matches("[a-z[^bc]]"));//false
        System.out.println("ab".matches("[a-zA-Z0-9]"));//false,因为[]里面只匹配一个字符
        System.out.println("-------------------------------");
        System.out.println("可".matches("."));//   .匹配任意字符但是如果\\.只是匹配小数点
        System.out.println(".".matches("\\."));
        System.out.println("可以".matches("."));//false
        System.out.println("3".matches("\\d]"));//   \d匹配0-9
        System.out.println("a".matches("\\d"));//false
        System.out.println(" ".matches("//s"));//  \s匹配空格
        System.out.println("a".matches("//s"));//false
        System.out.println("a".matches("//S"));// \S匹配非空
        System.out.println("".matches("//S"));//false
        System.out.println("a".matches("//w"));// \w 匹配a-z A-Z _ 0-9
        System.out.println("行".matches("//w"));//false
        System.out.println("行".matches("\\W"));//除了a-z A-Z 0-9 _
        System.out.println("a".matches("\\W"));//false
        System.out.println("---------------------------------");
        System.out.println("a".matches("\\w?"));//?代表出现一次或者0次
        System.out.println("".matches("\\w?"));//true
        System.out.println("abc".matches("\\w"));//false
        System.out.println("".matches("\\w*"));//*代表出现0次或者多次(包括1次)
        System.out.println("abcde".matches("\\w*"));
        System.out.println("a".matches("\\w*"));//false
        System.out.println("a".matches("\\w+"));//+代表出现1次或多次
        System.out.println("".matches("\\w+"));//false
        System.out.println("acsdw选".matches("\\w+"));//false
        System.out.println("ab2".matches("\\w{3}"));///{n}恰好出现n次
        System.out.println("abcd".matches("\\w{3}"));//false
        System.out.println("abcd".matches("\\w{3,}"));//>=3
        System.out.println("abcd".matches("\\w{3,7}"));//<=3 n <=7
        System.out.println("------------------------");
        System.out.println("Abc".matches("(?i)abc"));//()分组?i忽略大小写
        System.out.println("要么是三个字母要么是三个数字:"+"  \\d{3}|[a-zA-Z]{3}");
        System.out.println("aaa".matches("\\d{3}|[a-zA-Z]{3}"));
        System.out.println("a12".matches("\\d{3}|[a-zA-Z]{3}"));//false
    }
}
