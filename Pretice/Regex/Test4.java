package Pretice.Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Test4 {
    public static void main(String[] args) {
        String data="王肖然329,123456@qq.com蛋白质305,209978@aa.cn贾哲333,222222@aa.com毛嘉锋326郝天意316霍威郝308";
        System.out.println(data);
        String regex="\\w{2,}@\\w{2,20}(\\.\\w{2,10}){1,2}|\\d{3}";
        Pattern pattern=Pattern.compile(regex);
        Matcher matcher= pattern.matcher(data);
        while (matcher.find()){
            System.out.println(matcher.group());
        }
    }
}
