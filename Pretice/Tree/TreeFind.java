package Pretice.Tree;

import static Pretice.Tree.TreeInsert.root;

public class TreeFind {
    public static void find(int data){
        TreeNode temp=root;
        while (temp !=null){
            if (data> temp.getDate()){
                temp= temp.getRight();
            }else if (data< temp.getDate()){
                temp= temp.getLeft();
            }else {
                System.out.println("找到了");
                return;
            }
        }
        System.out.println("没找到");
    }
    public static void main(String[] args) {
        find(333);
    }
}
