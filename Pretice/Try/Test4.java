package Pretice.Try;
/*
try-catch-finall:除非结束虚拟机，不然还是会执行就算try里面有return语句还是会执行
 */
public class Test4 {
    public static void main(String[] args) {
        System.out.println(menth());
    }
    public static int  menth(){
        try{
            int []arr={1,2,3};
            System.out.println(arr[2]);
            return 100;
            //System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            System.out.println("执行了");
        }
        return 99;
    }
}
