package Pretice.Unkonw;

import java.util.HashSet;
import java.util.Set;

public class Test_4 {
    public static void main(String[] args) {
        Set<String> channelA=new HashSet<>();
        channelA.add("1111@qq.com");
        channelA.add("2222@qq.com");
        channelA.add("33333@qq.xom");
        Set<String>channelB=new HashSet<>();
        channelB.add("1111@qq.com");
        channelB.add("4444@qq.com");
        channelB.add("5555@qq.com");
        Set<String> channelC=new HashSet<>();
        channelC.add("1111@qq.com");
        channelC.add("6666@qq.com");
        channelC.add("2222@qq.com");
        System.out.println(channelA);
        channelA.addAll(channelB);
        System.out.println("并集(A+B)");
        System.out.println(channelA);
        System.out.println("--------------");
        channelC.retainAll(channelB);
        System.out.println("交集(C和B)");
        System.out.println(channelC);
        System.out.println("-------------");
        System.out.println("差集");
        channelA.removeAll(channelC);
        System.out.println(channelA);

    }
}
