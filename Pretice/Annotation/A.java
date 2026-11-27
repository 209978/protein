package Pretice.Annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.reflect.Type;

/**
 * 元注解
 * @Target:放在那个位置
 *         1.TYPE 类，接口
 *         2.FIELD 变量
 *         3.METHOD 方法
 *         4.PARAMETER 方法参数
 *         ......
 * @Retention:存活周期
 *         1.SOURCE:只在源码
 *         2.ClASS(默认): 字节码阶段 运行阶段不存在
 *         3.RUNTIME(开发常用): 一直到运行阶段
 *
 */
@Target(ElementType.TYPE)
public @interface A {
    String value();
    int number() default 10;
}
