package Pretice.NoteBook;


import java.util.HashMap;
import java.util.Scanner;

public class Hashsets {
    private HashMap<Integer,String> coinnames=new HashMap<Integer,String>();
    public Hashsets(){
        coinnames.put(1,"penny");
        coinnames.put(10,"dimme");
        coinnames.put(25,"quarter");
        coinnames.put(50,"half-dollar");
        coinnames.put(50,"五毛");//那么就会：50会输出五毛，覆盖原来的
        System.out.println("有多少key："+coinnames.keySet().size());//看看有多少哥key，虽然有两个50，但是算一个
        System.out.println(coinnames);
        for (Integer k:coinnames.keySet()){
            String s=coinnames.get(k);
            System.out.println(s);
        }
    }
    public String getName(int amount){
        return coinnames.getOrDefault(amount,"没找到");//如果找到就返回对应的String，否则返回没找到
        //跟这个一样
//        if(coinnames.containsKey(amount)){
//            return coinnames.getOrDefault(amount,"没找到");
//        }else{
//            return "没找到";
//        }
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int amount=in.nextInt();
        Hashsets coin=new Hashsets();
        String name=coin.getName(amount);
        System.out.println(name);
    }
}
