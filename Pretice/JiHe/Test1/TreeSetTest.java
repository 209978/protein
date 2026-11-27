package Pretice.JiHe.Test1;

import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
/*
TreeSet存的对象是根据comparetor来存的student是成绩一样然后根据名字来存，但是student1只根据成绩来存入
 */
public class TreeSetTest {
    public static void main(String[] args) {
        System.out.println("测试运行");
        Student s1=new Student("329","王肖然",91.5);
        Student s2=new Student("305","蛋白质",78.5);
        Student s3=new Student("308","毛小草",98);
        Student s4=new Student("326","洛天依",78.5);
        Student s5=new Student("316","霍威豪",69.5);
        Student s6=new Student("333","贾神",96);
        Set<Student>students=new TreeSet<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);
        students.add(new Student("301","donking",96));
        students.forEach(System.out::println);
        System.out.println("-----------------------");
        Set<Student>students1=new TreeSet<>(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
               return (int) (o1.getScore()-o2.getScore());
            }
        });
        students1.add(s1);
        students1.add(s2);
        students1.add(s3);
        students1.add(s4);
        students1.add(s5);
        students1.add(s6);
        Iterator<Student> iterator = students1.iterator();
        while (iterator.hasNext()){
            Student s=iterator.next();
            System.out.println(s);
        }
    }
}
