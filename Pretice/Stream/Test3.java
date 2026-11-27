package Pretice.Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
        //count是一个终结方法
        //foreach也是
        //min
        //max

 */
public class Test3 {
    public static void main(String[] args) {
        List<Student> students=new ArrayList<>();
        Collections.addAll(students,new Student("张三",18,170),new Student("李四",28,190),new Student("王五",15,160),new Student("赵六",8,175),new Student("王肖然",19,180),new Student("蛋白质",17,171),new Student("蛋白质",17,171));
        //统计年龄超过20岁的学的的人数
        //count()是给拿到的steam()里面的元素进行统计
        long count1 = students.stream().count();
        long count = students.stream().filter(s -> s.getAge() > 20).count();
        System.out.println("总人数"+count1+" 年龄超过20"+count);
        //count是一个终结方法
        Stream<Student> stream=students.stream();
        System.out.println(stream.count());
        //stream.forEach(System.out::println);//这个时候stream已经介绍了，用了了，再用要报错了  stream has already been operated upon or closed
        //找出身高最高的学生
        //students.stream().sorted((s1,s2)->Double.compare(s2.getHeight(),s1.getHeight())).limit(1).forEach(student -> System.out.println(student));
        //max方法返回的是一个Optional容(没学过)，get可以拿到，然后接收他
        Student student = students.stream().max((s1, s2) -> Double.compare(s1.getHeight(), s2.getHeight())).get();
        System.out.println(student);
        System.out.println("----------");
        //找到身高超过170的学生并放到一个集合里返回
        List<Student> list = students.stream().filter(student1 -> student1.getHeight() > 175).toList();
        list.forEach(System.out::println);
    }
}
