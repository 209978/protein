package Pretice.Annotation;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

@Book(bookname = "三国演义")
public class TestAnnotation {
    @Book(bookname = "水浒传")
    int a;
    @Book(bookname = "西游记",bookprice = 59.9)
    public void show(@Book(bookname = "红楼梦") String s){}
    @Test
    public void Test() throws NoSuchFieldException {
     //   获取类的字节码对象
        Class c= BookStore.class;
        //获取成员变量对象
        Field field= c.getDeclaredField("bookType");
        boolean flag=field.isAnnotationPresent(Book.class);// ✅ 判断【字段】上面有没有@Book注解，不是判断类c！
        if (flag){
            Book book=field.getDeclaredAnnotation(Book.class);
            String string=book.bookname();
            double p=book.bookprice();
            System.out.println(string+":"+p);
        }
    }
}
