package Pretice.LambdaTest;

import java.util.Arrays;
import java.util.Comparator;

public class Test5 {
    public static void main(String[] args) {
        String[] strings=new String[]{"boby","angle","Andy","dlei","caocao","Babo","jack","Cici","Bilbil"};
        //默认是有大小写[Andy, Babo, Bilbil, Cici, angle, boby, caocao, dlei, jack]
        //Arrays.sort(strings);
        //忽略大小写，匿名内部类
//        Arrays.sort(strings, new Comparator<String>() {
//            @Override
//            public int compare(String o1, String o2) {
//                return o1.compareToIgnoreCase(o2);
//            }
//        });
        //Lambda表达式

        Arrays.sort(strings,(s1,s2)->s1.compareToIgnoreCase(s2));
        //简化
        //Arrays.sort(strings, String::compareToIgnoreCase);
        System.out.println(Arrays.toString(strings));
    }
}
