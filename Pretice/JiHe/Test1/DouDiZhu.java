package Pretice.JiHe.Test1;

import java.util.*;

public class DouDiZhu {
    public static void main(String[] args) {
        //准备扑克
        Map<Integer,String>map=new HashMap<>();
        String[]HuaSe=new String[]{"♥","♠","♦","♣"};
        String[]Shuzi=new String[]{"2","A","K","Q","J","10","9","8","7","6","5","4","3"};
        map.put(0,"🤡");
        map.put(1,"🃏");
        int x=2;
        for (String s1:Shuzi){
            for (String s2:HuaSe){
                map.put(x++,s2+s1);
            }
        }
        map.forEach((key,value)-> System.out.println(key+"   "+value));
        //打乱扑克
        List<Integer> list=new ArrayList<>(map.keySet());
        System.out.println("原来的顺序"+list);
        Collections.shuffle(list);
        System.out.println("打乱后的顺序"+list);
        //给玩家发牌
        TreeSet<Integer> playOne=new TreeSet<>();
        TreeSet<Integer> playTwo=new TreeSet<>();
        TreeSet<Integer> playThree=new TreeSet<>();
        TreeSet<Integer> diPai=new TreeSet<>();
        for (int i = 0; i < list.size()-3; i++) {
            if (i%3==0){
                playOne.add(list.get(i));
            }else if (i%3==1) {
                playTwo.add(list.get(i));
            }else {
                playThree.add(list.get(i));
            }
        }
        diPai.add(list.get(51));
        diPai.add(list.get(52));
        diPai.add(list.get(53));
        //看牌
        //ctrl+alt+M
        extracted("玩家一", playOne, map);
        extracted("玩家二", playTwo, map);
        extracted("玩家三", playThree, map);
        System.out.println("底牌");
        for (Integer key:diPai){
            String s=map.get(key);
            System.out.print(s+" ");
        }
    }

    private static void extracted(String Player, TreeSet<Integer> playOne, Map<Integer, String> map) {
        System.out.println(Player);
        for (Integer key : playOne) {
            String s = map.get(key);
            System.out.print(s + " ");
        }
        System.out.println();
    }
}
