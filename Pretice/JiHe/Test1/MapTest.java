package Pretice.JiHe.Test1;

import java.util.*;
import java.util.function.BiConsumer;

public class MapTest {
    public static void main(String[] args) {
        Map<String, Double>map=new HashMap<>();
        map.put("王肖然",185.1);
        map.put("贾哲",165.5);
        map.put("蛋白质",170.1);
        map.put("毛小草",172.2);
        map.put("霍威豪",170.0);
        map.put("郝天意",180.1);
        Set<Map.Entry<String, Double>> entries = map.entrySet();
        for (Map.Entry<String,Double>entry:entries){
            String key=entry.getKey();
            double value=entry.getValue();
            System.out.println(key+value);
        }
        //比较方便的d
        map.forEach(new BiConsumer<String, Double>() {
            @Override
            public void accept(String string, Double aDouble) {
                System.out.println(string+aDouble);
            }
        });
        System.out.println("--------------------------");
        map.forEach((key,value)-> System.out.println(key+"-->"+value));
    }
}
