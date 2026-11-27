package Pretice.JiHe.Test1;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/*
TreeMap 依靠 compareTo 判断重复，不看 equals 和 hashCode。

HashMap / HashSet（哈希集合）
必须重写：
equals() + hashCode()
不需要写 compareTo / Comparator。
判断重复：依靠哈希值 + equals 对比内容。


TreeMap / TreeSet（有序集合）
不需要 equals 和 hashCode！
只看比较规则，二选一：
*
 */

/**
 *
 */
public class TreeMapTest {
    public static void main(String[] args) {
        //reeMap 会自动按照 key 字典序升序排列
        Map<String,Integer> students=new TreeMap<>();
        students.put("李四",79);
        students.put("张三",99);
        students.put("赵六",78);
        students.put("王五",69);
        students.forEach((key,value)-> System.out.println(key+" "+value));
        Map<Integer,Double> scoers=new TreeMap<>(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        //Map<Integer,Double> scoers=new TreeMap<>((o1,o2)->o2-o1);
        scoers.put(305,99.1);
        scoers.put(308,96.1);
        scoers.put(326,69.1);
        scoers.put(333,91.0);
        scoers.put(316,78.0);
        scoers.forEach((key,value)-> System.out.println(key+" "+value));
        System.out.println("----------------------");
        Map<Student,String>map=new TreeMap<>();
        map.put(new Student("305","蛋白质",100),"南阳");
        map.put(new Student("306","protein",100),"北京");
        //map.put(new Student("308","霍威豪",78),"驻马店");
        map.put(new Student("316","郝天意",91),"鹤壁");
        map.put(new Student("326","毛小草",69),"驻马店");
        map.put(new Student("333","贾哲",69),"禹州");
        System.out.println(map);
        System.out.println("---------------------");
        Map<Student,String>map1=new TreeMap<>((Student s1,Student s2)-> Double.compare(s1.getScore(), s2.getScore()));
        map1.put(new Student("305","蛋白质",100),"南阳");
        map1.put(new Student("306","protein",100),"北京");
        //map.put(new Student("308","霍威豪",78),"驻马店");
        map1.put(new Student("316","郝天意",91),"鹤壁");
        map1.put(new Student("326","毛小草",69),"驻马店");
        map1.put(new Student("333","贾哲",69),"禹州");
        System.out.println(map1);
    }
}
