package Pretice.Unkonw;

class Value{
    private int i;
    public void set(int i){
        this.i=i;
    }
    public int getset(){
        return i;
    }
}
public class Each {
    public static void main(String[] args) {
        Value[] a=new Value[10];
        for(int i=0;i<a.length;i++){
            a[i]=new Value();
            a[i].set(i);
        }
        for(Value v:a){
            System.out.println(v.getset());
            v.set(0);
        }
        System.out.println("-------------------");
        for (Value v:a){
            System.out.println(v.getset());
        }
    }
}
