package Pretice.Annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Book(bookname = "红楼梦")
public class BookStore {
    @Book(bookname = "三国演义")
    private String bookType;
    @Book(bookname = "水浒传",bookprice = 9.9)
    public BookStore(String bookType){
        this.bookType=bookType;
    }
    @Book(bookname = "西游记",bookprice = 59.9)
    public void buyBook(){
        System.out.println("卖..............");
    }
}
