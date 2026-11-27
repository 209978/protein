package Pretice.Date;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateTestJdkOver8 {
    public static void main(String[] args) {
        //LocalDate localDate=new LocalDate();没有无参构造法
        LocalDate localDate=LocalDate.now();
        System.out.println(localDate);
        int year=localDate.getYear();
        int month=localDate.getMonthValue();
        int day=localDate.getDayOfMonth();
        System.out.println(year+"年"+month+"月"+day+"日");
        System.out.println("一天后");
        LocalDate localDate1=localDate.plusDays(1);
        System.out.println(localDate1);
        System.out.println("一年后");
        //加是plus减法minus
        LocalDate localDate2=localDate.plusYears(1);
        System.out.println(localDate);
        System.out.println("指定年月日");
        LocalDate localDate3= LocalDate.of(2006,7,16);
        System.out.println("brithday "+localDate3);
        System.out.println("时间"+localDate);
        LocalDate localDate4=localDate.withYear(2007);
        System.out.println("将今年改为特定的年"+localDate4);//注意localDate是不变的
        LocalDate localDate5=localDate.withMonth(7);
        System.out.println("将今月改为特定月"+localDate5);
        System.out.println("------------------------------");
        LocalTime localTime=LocalTime.now();
        System.out.println("现在的时间"+localTime);
        LocalTime localTime1=localTime.plusHours(1);
        System.out.println("现在的时间加一个小时"+localTime1);
        LocalTime localTime2=LocalTime.of(13,14,52);
        System.out.println("设定特定的时间"+localTime2);
        LocalTime localTime3=localTime.withHour(11);
        System.out.println("现在的时间"+localTime);
        System.out.println("将现在的时间改"+localTime3);//注意是新创建了一个对象原来的没变
        System.out.println("-----------------------");
        LocalDateTime localDateTime=LocalDateTime.now();
        System.out.println("现在的具体时间"+localDateTime);
        System.out.println("方法都一样,不想写了");
        LocalDateTime localDateTime1=LocalDateTime.of(localDate,localTime);
        System.out.println("现在的具体时间"+localDateTime);

    }
}
