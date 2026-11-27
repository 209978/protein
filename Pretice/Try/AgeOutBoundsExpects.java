package Pretice.Try;

public class AgeOutBoundsExpects extends RuntimeException{
    public AgeOutBoundsExpects() {
    }

    public AgeOutBoundsExpects(String message) {
        super(message);
    }
}
class SexExpects extends Exception {
    public SexExpects() {
    }

    public SexExpects(String message) {
        super(message);
    }
}
/*承 RuntimeException：不受检异常，调用方法不用写 throws、不用强制 try-catch，代码能直接跑。
继承 Exception：受检异常（编译异常），规则强制要求：
抛出异常的方法上必须声明 throws 自定义异常类
调用该方法时，要么 try-catch 捕获，要么继续往上抛 throws
 */