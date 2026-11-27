package Pretice.Unkonw;

import java.util.*;

class Student1 implements Comparable<Student1>{
    public String id;
    public String name;
    public double score;

    public Student1() {
    }

    public Student1(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int compareTo(Student1 o) {
        return  Double.compare(this.score,o.score);
    }

    @Override
    public String toString() {
        return "Pretice.Unkonw.Student1{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", score=" + score +
                '}';
    }
}
class StudentManger{
    public static List<Student1> list=new ArrayList<>();
    public void add(String id,String name,double score){
        if (!exist(id)){
            list.add(new Student1(id,name,score));
        }
        else {
            System.out.println("已存在学生");
        }
    }
    public void remove(String id){
        if (exist(id)){
            list.remove(find(id));
        }
    }
    public Student1 find(String id){
        for (Student1 student1:list){
            if (student1.id.equals(id)){
                return student1;
            }
        }
        return null;
    }
    public boolean exist(String id){
        for (Student1 student1:list){
            if (student1.id.equals(id)){
                return true;
            }
        }
        return false;
    }
    public void PrintfOver60(){
        for (Student1 student1:list){
            if (student1.score>=60){
                System.out.println(student1);
            }
        }
    }
    public void Printf(){
        for (Student1 student1:list){
            System.out.println(student1);
        }
    }
}
public class Main1111 {
    public static void main(String[] args) {
        StudentManger studentManger=new StudentManger();
        Scanner in=new Scanner(System.in);
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        StudentManger.list.add(new Student1("in.next()","in.next()",in.nextDouble()));
        in.close();
        System.out.println("排序前的位置");
        studentManger.Printf();
        System.out.println("排序后的位置");
        Collections.sort(StudentManger.list);
        studentManger.Printf();
        System.out.println("成绩高于60");
        studentManger.PrintfOver60();

    }
}
