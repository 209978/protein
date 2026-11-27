package Pretice.JiHe.Test1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TouPiaoTongJi {
    public static void main(String[] args) {
        Map<String,Integer>map=new HashMap<>();
        String [] strings=new String[80];
        Random x=new Random();
        for (int i = 0; i < strings.length; i++) {
            strings[i]=(char)(x.nextInt(4)+65)+"";//ABCD 的阿斯玛值
        }
        System.out.println(Arrays.toString(strings));
        for (int i = 0; i < strings.length; i++) {
            if (map.containsKey(strings[i])) {
                map.put(strings[i], map.get(strings[i]) + 1);
            } else {
                map.put(strings[i], 1);
            }
        }
        map.forEach((key,value)-> System.out.println(key+"-->"+value));
    }
}
