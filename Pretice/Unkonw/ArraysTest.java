package Pretice.Unkonw;
import java.util.Arrays;

public class ArraysTest {
    public static void main(String[] args) {
        int []arr=new int[]{11,2,133,14,55,142,32};
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int[] arr2 = Arrays.copyOfRange(arr, 0, 4);//包含左边界但不包含右边界
        System.out.println(Arrays.toString(arr2));
        int[] arr3=Arrays.copyOf(arr,10);
        System.out.println(Arrays.toString(arr3));
        System.out.println(Arrays.equals(arr,arr2));
        Arrays.fill(arr3,arr.length,arr3.length,6);//填充:从开始下表到结束，把元素全部填充为值
        int[] arr5=new int[3];
        Arrays.fill(arr5,1);
        System.out.println(Arrays.toString(arr5));;
        System.out.println(Arrays.toString(arr3));
        //二分查找 (前提数组升序);
        int index1=Arrays.binarySearch(arr,2);//找到的话返回元素对应下表，没找到返回插入点下表
        System.out.println(index1);
        int index2=Arrays.binarySearch(arr,22);
        System.out.println(-index2+1);
    }
}