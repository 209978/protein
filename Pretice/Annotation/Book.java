package Pretice.Annotation;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * 自定义注解
 * public @interface 名字{
 *     public 属性类型 属性名() default 默认值
 * }
 * 一个注解要是只有一个value属性，在使用注解时  他的属性可以不写 直接给值
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface Book {
    public String bookname();
    public double bookprice() default 9.9;
}
