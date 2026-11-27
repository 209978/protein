package Pretice.Date;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class DateTestJdkOver82 {
    public static void main(String[] args) {
        Instant instant=Instant.now();
        System.out.println(instant);
        System.out.println(instant.getEpochSecond());//得到毫秒值
        System.out.println(instant.getNano());// 得到不到毫秒的值
        System.out.println("----------------------");
        LocalDateTime localDateTime=LocalDateTime.now();
        System.out.println("格式化");
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH时mm分ss秒");
        String time=localDateTime.format(dateTimeFormatter);
        System.out.println(time);
        DateTimeFormatter dateTimeFormatter1=DateTimeFormatter.ofPattern("yyyy年MM月dd日");
        LocalDate localDate=LocalDate.now();
        localDate.format(dateTimeFormatter1);
        System.out.println(localDate);
        System.out.println("解析");
        LocalDateTime dateTime=LocalDateTime.parse("2006-07-25 13:14:05",DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));//后面要接受一个DateTimeFormatter,而且格式要跟前面的匹配上
        System.out.println(dateTime);
        LocalDate date=LocalDate.parse("2007-07-15",DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println(date);
        System.out.println("------------------------------------");
//        LocalDateTime localDateTime1=LocalDateTime.of(2000,1,1,1,1,1);
//        LocalDateTime localDateTime2=LocalDateTime.of(2001,12,12,12,12,12);
//        Period period=Period.between(localDateTime1,localDateTime2);
//        为什么报错了因为Period只接受LocalData
        LocalDate localDate1=LocalDate.of(2000,1,1);
        LocalDate localDate2=LocalDate.of(2001,12,12);
        Period period=Period.between(localDate1,localDate2);
        int year=period.getYears();
        int month= period.getMonths();
        int day= period.getDays();
        System.out.println("相差"+year+"年"+month+"月"+day+"天");
        System.out.println("-----------------------------");
        LocalDateTime localDateTime1=LocalDateTime.of(2100,1,1,1,1,1);
        LocalDateTime localDateTime2=LocalDateTime.of(2101,1,1,12,12);
        Duration duration=Duration.between(localDateTime1,localDateTime2);
        long hours3=duration.toHours();//将时间差全变成为小时差
        long minute=duration.toMinutes();
        System.out.println(hours3);
        System.out.println(minute);
    }
}
