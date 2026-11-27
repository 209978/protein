package Pretice.JiHe.Test1;

import java.util.*;

public class CollectionsTest {
    public static void main(String[] args) {
        List<String>list=new ArrayList<>();
        Collections.addAll(list,"张三","李四","王五","赵六");
        System.out.println(list);
        Collections.shuffle(list);//将list集合打乱顺序
        System.out.println(list);
        System.out.println("-------------------");
        List<Integer>list1=new ArrayList<>();
        list1.add(1);
        list1.add(6);
        list1.add(5);
        list1.add(4);
        list1.add(8);
        list1.add(0);
        System.out.println(list1);
        Collections.sort(list1);
        System.out.println(list1);//Ineger他重写了comparetor默认升序排序
        List<Student>students=new ArrayList<>();
        Student s1=new Student("329","王肖然",91.5);
        Student s2=new Student("305","蛋白质",78.5);
        Student s3=new Student("308","毛小草",98);
        Student s4=new Student("326","洛天依",78.5);
        Student s5=new Student("316","霍威豪",69.5);
        Student s6=new Student("333","贾神",96);
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                int scoreCmp = Double.compare(o2.getScore(), o1.getScore());
                return scoreCmp != 0 ? scoreCmp : o1.getName().compareTo(o2.getName());
            }
        });
        System.out.println(students);
        Collections.sort(students,((o1, o2) -> (int) (o1.getScore()- o2.getScore())));
        System.out.println("---------------------");
        System.out.println(students);
    }
}
