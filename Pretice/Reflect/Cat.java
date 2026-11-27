package Pretice.Reflect;

public class Cat {
    public static int a;
    private String name;
    private  int age;

    public Cat() {
    }

    public Cat(String name) {
        this.name = name;
    }
    private Cat(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void run(){
        System.out.println("跑跑跑跑");
    }
    private String eat(String s){
        System.out.println("吃吃吃");
        return "吃"+s;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static int getA() {
        return a;
    }

    public static void setA(int a) {
        Cat.a = a;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
