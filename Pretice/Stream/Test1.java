package Pretice.Stream;

import java.util.*;
import java.util.stream.Stream;

/*
双列集合不能用steam要先变成单列集合再调用steam
 */
public class Test1 {
    public static void main(String[] args) {
        List<String> list=new ArrayList<>();
        Collections.addAll(list,"张三","李四","王五","赵六","李七");
        //list.stream()返回的是Strea对象
//        Stream<String> stream = list.stream();
//        stream.forEach(s-> System.out.println(s));
//        forEach就是获取stream里面的每一个元素
        list.stream().forEach(s-> System.out.println(s));
        System.out.println("-----------------------");
        //双列集合
        Map<String,String>map=new HashMap<>();
        map.put("张三","111");
        map.put("李四","222");
        map.put("王五","333");
        map.put("赵六","444");
        Set<String>set=map.keySet();
        set.stream().forEach(System.out::println);
        System.out.println("-------------------");
        set.stream().forEach(string -> System.out.println(map.get(string)));
        System.out.println("-------------------");
        Set<Map.Entry<String, String>> entries = map.entrySet();
        entries.stream().forEach((Map.Entry<String, String> jianzhidui)->{
            System.out.println(jianzhidui.getKey()+"  "+jianzhidui.getValue());
        });
//        entries.stream().forEach(a-> System.out.println(a.getKey()+"  "+a.getValue()));
        //数组
         int[]arr=new int[]{1,2,3,4,5,6};
        Arrays.stream(arr).forEach(a-> System.out.println(a));
    }
}
