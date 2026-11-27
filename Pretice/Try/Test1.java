package Pretice.Try;

public class Test1 {
    public static void main(String[] args) {
        try {
            checkSex('v');
        } catch (SexExpects e) {
            System.out.println(e.getMessage());
        }
        try {
            checkAge(199);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        try {
            checkSex('n');
        } catch (SexExpects e) {
            throw new RuntimeException(e);
        }
    }
    public static void checkAge(int age){
        if (age>=0 && age<=150){
            System.out.println("age = " + age);
        }else {
            //System.out.println("名字不合法");
            throw new AgeOutBoundsExpects(age+"年龄不合法");
        }
    }

    public static void checkSex(char character) throws SexExpects {
        if (character=='男' || character=='女'){
            System.out.println("性别合法");
        }else {
            //System.out.println("性别不合法");
            throw new SexExpects(character+"性别不合法");
        }
    }
}