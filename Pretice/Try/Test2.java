package Pretice.Try;


import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("请输入您的生日:xxxx-xx-xx,输入quit结束");
        while (true) {
            String birthday=in.nextLine();
            if (birthday.equals("quit")){
                System.out.println("退出");
                break;
            }
            try {
                checkLifedTime(birthday);
            } catch (Exception e) {
                System.out.println("格式错误xxxx-xx-xx");
            }
        }
    }
    public static void checkLifedTime(String birthday){
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate=LocalDate.now();
        LocalDate JieXiBirthday=LocalDate.parse(birthday,dateTimeFormatter);
        if (JieXiBirthday.isAfter(localDate)){
                System.out.println("生日不能是未来");
                throw new RuntimeException();
        }
        Period period = Period.between(JieXiBirthday, localDate);
        System.out.printf("存活：%d年%d月%d天\n", period.getYears(), period.getMonths(), period.getDays());
        }
    }

