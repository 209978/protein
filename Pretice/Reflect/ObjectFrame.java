package Pretice.Reflect;

import org.junit.jupiter.api.Test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.lang.reflect.Field;

public class ObjectFrame {
    //这是个方法是接受任意的对象获取其中的变量
    public static void saveObject(Object object){
        //创建字符输出流
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("a.txt",true))) {
            Class c=object.getClass();
            Field []fields=c.getDeclaredFields();
            bufferedWriter.write("====================="+c.getSimpleName()+"==========================");
            bufferedWriter.newLine();
            for (Field field:fields){
                field.setAccessible(true);
                String name=field.getName();
                Object value=field.get(object);
                bufferedWriter.write(name+"="+value);
                bufferedWriter.newLine();
                bufferedWriter.flush();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    @Test
    public void Test(){
        Student student=new Student("王肖然",18,91);
        Student student1=new Student("贾哲",17,78);
        Student student2=new Student("蛋白质",20,99);
        Cat cat=new Cat("小花");
        Teacher teacher=new Teacher("化学老师",18,1001);
        ObjectFrame.saveObject(student);
        ObjectFrame.saveObject(student1);
        ObjectFrame.saveObject(student2);
        ObjectFrame.saveObject(cat);
        ObjectFrame.saveObject(teacher);
    }
}
class Student {
    private String name;
    private int age;
    private double score;

    public Student(String name, int age, double score) {
        this.name = name;
        this.age = age;
        this.score = score;
    }
}
class Teacher {
    private String name;
    private int age;
    private int ID;

    public Teacher(String name, int age, int ID) {
        this.name = name;
        this.age = age;
        this.ID = ID;
    }
}