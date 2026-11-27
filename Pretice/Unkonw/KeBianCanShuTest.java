package Pretice.Unkonw;

public class KeBianCanShuTest {
    public static void sum(int ...arr){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        sum();
        System.out.println("------");
        sum(1,2,3,4,5);
        System.out.println("------");
        sum(1,2,3,2,2,2,2);
        System.out.println("------");
        sum(new int[]{1,2,3,4,5,6});
    }
}
