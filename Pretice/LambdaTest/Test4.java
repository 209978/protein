package Pretice.LambdaTest;

import java.util.Arrays;
import java.util.Comparator;

public class Test4 {
    public static void main(String[] args) {
        Student[] students=new Student[3];
        students[0]=new Student("王肖然",91);
        students[1]=new Student("贾哲",78);
        students[2]=new Student("蛋白质",99);
        //匿名内部类
//        Arrays.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student o1, Student o2) {
//                return o1.getAge()-o2.getAge();
//            }
//        });
        //Lambda表达式
        //Arrays.sort(students,(Student o1,Student o2) ->{return o1.getAge()- o2.getAge();});
        //简化
//        Arrays.sort(students,(o1,o2)->o1.getAge()-o2.getAge());
        //静态方法引用,不用创建对象
        Arrays.sort(students,StudentManger::compareByAge);
        System.out.println(Arrays.toString(students));
        System.out.println("------------------------------");
        StudentManger studentManger=new StudentManger();
        Arrays.sort(students,studentManger::compareByAgeDesc);
        System.out.println(Arrays.toString(students));
    }
}
class StudentManger{
    public static int compareByAge(Student o1,Student o2){
        return o1.getAge()-o2.getAge();
    }
    public int compareByAgeDesc(Student o1,Student o2){
        return -(o1.getAge()- o2.getAge());
    }
}
