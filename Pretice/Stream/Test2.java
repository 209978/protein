package Pretice.Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;
/*
Stream<T> filter(Predicate<? super T> predicate) 用于对流中的数据进行过滤。
Stream<>sorted() 对元素进行升序排序
Stream<T> sorted(Comparator<? super T> comparator)按照指定规则排序
Stream<T> limit(long maxSize)  获取前几个元素
Stream<T> skip(long n) 跳过前几个元素
Stream<T> distinct()去除流中重复的元素。
<R> Stream<R> map(Function<? super T,? extends R> mapper)对元素进行加工，并返回对应的新流
static<T> Stream<T> concat(Stream a,Stream b)合并a和b两个流为一个流
 */
public class Test2 {
    public static void main(String[] args) {
        List<Double> scores=new ArrayList<>();
        Collections.addAll(scores,99.1,78.1,69.0,96.0,91.0,59.5,37.1);
        //找到成绩大于60，并升序后输出
        //scores.stream().filter((Double score)->{return score>=60;}).sorted().forEach((Double s)->{System.out.println(s);});
        scores.stream().filter( score -> score>=60).sorted().forEach(System.out::println);
        List <Student> students=new ArrayList<>();
        Collections.addAll(students,new Student("张三",18,170),new Student("李四",28,190),new Student("王五",15,160),new Student("赵六",8,175),new Student("王肖然",19,180),new Student("蛋白质",17,171),new Student("蛋白质",17,171));
        students.stream().forEach(System.out::println);
        System.out.println("去重后");
        students.stream().distinct().forEach(System.out::println);
        //找出年龄大于15，且年龄小于等于20的学生，并按照年龄降序
        System.out.println("----------------------------");
        //sored()是根据Student里面的compare来比较的，如果没写要在用的时候自己写
        //students.stream().filter((Student s)->{return  s.getAge()>=15 && s.getAge()<=20;}).sorted((o1,o2)-> o2.getAge()- o1.getAge()).forEach((Student s)->{System.out.println(s);});
        students.stream().filter(s->s.getAge()>=15 && s.getAge()<=20).sorted((o1,o2)-> o2.getAge()- o1.getAge()).forEach(System.out::println);
        System.out.println("---------------------------");
        //取出身高前三高的学生并输出
        students.stream().sorted((s1,s2)->Double.compare(s2.getHeight(), s1.getHeight())).limit(3).forEach(System.out::println);
        System.out.println("-------------------------");
        //取出身高倒数两名的学生，并输出
        students.stream().sorted((s1,s2)->Double.compare(s1.getHeight(),s2.getHeight())).limit(2).forEach(System.out::println);
        //找出身高超过168的学生的名字，并去重复
        students.stream().filter(student -> student.getHeight()>168).distinct().forEach(System.out::println);
        System.out.println("---------------");
        String[]strings1=new String[]{"1","2","3","4"};
        List<String>list=new ArrayList<>();
        Collections.addAll(list,"张三","李四","王五","赵六");
        list.stream().map((String s)->{return new Student(s);}).forEach(System.out::println);
        System.out.println("-------------------");
        List<String>list1=new ArrayList<>();
        Collections.addAll(list1,"111","222","333");
        list1.stream().map((String s)->{return Integer.parseInt(s);}).forEach(System.out::println);
        Stream<String> concat = Stream.concat(list.stream(), list1.stream());
        concat.forEach((String s)->{System.out.println(s);});
        System.out.println("--------------------");
        Stream.concat(list1.stream(),list.stream()).forEach(System.out::println);
    }
}
