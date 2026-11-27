package Pretice.NoteBook;


import java.util.ArrayList;

public class Notebook {
    private ArrayList<String>notes=new ArrayList<>();//只能存放String类型，
    private int size=0;
    public void add(String s){
        notes.add(s);//note.add(10)就不行因为只能是String，10是int
        //size++可以用来计数，但是ArryList有自己的计数方法
    }
    public void add(String s,int loction){
        notes.add(loction,s);   //将s存到notes的特定位置
    }
    public int getSize(){
        return notes.size();
    }
    public String getNote(int index){
        return notes.get(index);
    }
    public void removeNote(int index){
        notes.remove(index);
    }
    public String[] list(){
        String[] a=new String[notes.size()];
//        for (int i=0;i< notes.size();i++){
//            a[i]=notes.get(i);
//        }
        notes.toArray(a);  //帮把notes给a
        return a;
    }
    public static void main(String[] args) {
        Notebook nb=new Notebook();
        nb.add("first");
        nb.add("second");
        nb.add("thrid");
        nb.add("zore" ,0);
        System.out.println(nb.getSize());
        System.out.println(nb.getNote(0));    //获取第0个，跟数组一样不能越界
        System.out.println("------------------------");
        nb.removeNote(1);
        String[] a=nb.list();
        for (String s:a){
            System.out.println(s);
        }

    }
}
