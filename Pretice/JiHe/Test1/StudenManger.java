package Pretice.JiHe.Test1;

import java.util.*;

public class StudenManger {
    List<Student>list=new ArrayList<>();
     Scanner in =new Scanner(System.in);
     public static void show(){
         System.out.println("1.添加");
         System.out.println("2.删除");
         System.out.println("3.查找");
         System.out.println("4.成绩单");
         System.out.println("5.不及格的人");
         System.out.println("6.平均分，最高分，最低分");
         System.out.println("7.统计");
     }
     public  void Caozuo(int x){
         switch (x){
             case 1: add(); break;
             case 2: remove(); break;
             case 3: find(); break;
             case 4: Print();break;
             case 5: PrintOver60(); break;
             case 6: TongJiOne(); break;
             case 7:TonfJiTwo(); break;
             default:
                 System.out.println("输入序号错误"); break;
         }
     }
    //根据学号添加学生
    public void add(){
        System.out.println("请输入学生的ID");
        boolean flag=false;
        String id=in.next();
        for (Student student:list){
            if (student.getId().equals(id)){
                System.out.println("学号重复，拒绝添加");
                flag=true;
                break;
            }
        }
        if (!flag) {
            list.add(new Student(id,in.next(),in.nextDouble()));
        }
    }
    public void remove(){
        System.out.println("请输入要删除学生的ID");
        boolean flag=false;
        String id=in.next();
        for (int i = 0; i < list.size(); i++) {
            Student s=list.get(i);
            if (s.getId().equals(id)){
                list.remove(i);
                flag=true;
                break;
            }
        }
        if (!flag) {
            System.out.println("不存在该学生");
        }else {
            System.out.println("删除成功");
        }
    }
    public void find(){
        System.out.println("请输入要查询的学生的ID");
            String id=in.next();
            boolean flag=false;
            for (Student student:list) {
                if (student.getId().equals(id)) {
                    System.out.println(student);
                    flag=true;
                    break;
                }
            }
        if (!flag) {
            System.out.println("没找到该学生");
        }
    }
    public void Print(){
        Collections.sort(list, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return Double.compare(o1.getScore(),o2.getScore());
            }
        });
    }
    public  void PrintOver60(){
        for (Student student:list){
            if (student.getScore()<60){
                System.out.println(student);
            }
        }
    }
    public void TongJiOne(){
        double sum=0;
        double max=list.get(0).getScore();
        double min=list.get(0).getScore();
        for (Student student:list){
            if (student.getScore()>max){
                max=student.getScore();
            }
            if (student.getScore()<min){
                min=student.getScore();
            }
            sum+=student.getScore();
        }
        System.out.println("平均分为："+(sum/list.size()));
        System.out.println("最高分为："+max);
        System.out.println("最低分为："+min);
    }
    public void TonfJiTwo(){
        int a=0;
        int b=0;
        int c=0;
        int d=0;
        int e=0;
        for (Student student:list){
            if (student.getScore()>=90)a++;
            else if (student.getScore()>=80)b++;
            else if (student.getScore()>=70)c++;
            else if (student.getScore()>=60)d++;
            else e++;
        }
        System.out.println("优秀："+a);
        System.out.println("良好："+b);
        System.out.println("中等："+c);
        System.out.println("及格："+d);
        System.out.println("不及格："+e);
    }
    }

