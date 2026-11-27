package Pretice.Try;

import java.util.Objects;

public class Test3 {
    public static void main(String[] args) {
        Student student=new Student();
        try {
            student.setName("张三");
            student.setAge(151);
            student.setSex("男");
            System.out.println(student);
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("结束");
    }
}
class Student {
    private   int age;
    private  String name;
    private String sex;

    public Student() {
    }

    public Student(int age, String name, String sex) {
        this.age = age;
        this.name = name;
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age>=0 && age<=150) {
            this.age = age;
        }
        else {
            throw new AgeExpects("年龄错误");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        if (sex.equals("男")||sex.equals("女")) {
            this.sex = sex;
        }else {
            throw new SexExpectsTwo("性别错误");
        }
    }
}
class AgeExpects extends RuntimeException{
    public AgeExpects() {
    }

    public AgeExpects(String message) {
        super(message);
    }
}
class SexExpectsTwo extends RuntimeException{
    public SexExpectsTwo() {
    }

    public SexExpectsTwo(String message) {
        super(message);
    }
}