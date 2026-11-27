package Pretice.Unkonw;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public record ArraysListtest() {
    public static void main(String[] args) {
        List<String>list=new ArrayList<>();
        list.add("张三");
        list.add("李四");
        list.add("王五");
        list.add("赵六");
        list.add("五七");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()){
            String s=iterator.next();
            System.out.println(s);
        }
    }
}
