package Pretice.Date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateTestJDK8 {
    public static void main(String[] args) {
        Date date=new Date();
        System.out.println(date);
        SimpleDateFormat dateFormat=new SimpleDateFormat("yyyy年mm月dd日 hh:mm:ss");
        String date1=dateFormat.format(date);
        System.out.println(date1);
        long l=date.getTime();
        System.out.println(l);
        System.out.println("--------------------------");
        String date2="2026-06-07";
        SimpleDateFormat simpleDateFormat1=new SimpleDateFormat("yyyy-mm-dd");
        try {
            Date date3=simpleDateFormat1.parse(date2);
            System.out.println(date3);
            long ll=date3.getTime();
            System.out.println(ll);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        System.out.println("------------------------------");
        //Calendar calendar=new Character();
        //为什么不行？以为Calend是抽象类，不能直接创建对象
        Calendar calendar=Calendar.getInstance();
        System.out.println(calendar);
        System.out.println(calendar.get(Calendar.YEAR));//静态变量
        System.out.println(calendar.get(Calendar.MONTH)+1);//为什么要加1？因为一月是0
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println("-----------");
        calendar.set(Calendar.YEAR,2027);//给当前日历时间设定为具体时间
        calendar.add(Calendar.MONTH,1);//给当前日历的月份+1;
        System.out.println(calendar.get(Calendar.YEAR));
        System.out.println(calendar.get(Calendar.MONTH)+1);
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
    }
}
