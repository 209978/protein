package Pretice.LambdaTest;

public class Test6 {
    public static void main(String[] args) {
        InteA inteA=(String string, int age)->{return new Student(string,age);};
        //InteA inteB= Student::new;
        Student student=inteA.creat("郝神",91);
    }
}
interface InteA{
    public abstract Student creat(String string,int age);
}
