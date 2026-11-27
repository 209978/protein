package Pretice.Tree;

public class TestBianLi {
    /*
    前序便利,当前节点->左节点->右节点
     */
    public static void pre(TreeNode cur){
        if (cur==null){
            return;
        }
        System.out.println(cur.getData());
        pre(cur.getLeft());
        pre(cur.getRight());
    }
    /*
    中序遍历
     */
    public static void mid(TreeNode cur){
        if (cur==null){
            return;
        }
        mid(cur.getLeft());
        System.out.println(cur.getData());
        mid(cur.getRight());
    }
    /*
    后序遍历
     */
    public static void hou(TreeNode cur){
        if (cur==null){
            return;
        }
        hou(cur.getLeft());
        hou(cur.getRight());
        System.out.println(cur.getData());
    }
    public static void main(String[] args) {
        TreeNode A=new TreeNode("A");
        TreeNode B=new TreeNode("B");
        TreeNode C=new TreeNode("C");
        TreeNode D=new TreeNode("D");
        TreeNode E=new TreeNode("E");
        TreeNode F=new TreeNode("F");
        TreeNode G=new TreeNode("G");
        TreeNode H=new TreeNode("H");
        A.setLeft(B);
        A.setRight(C);
        B.setLeft(D);
        B.setRight(E);
        D.setLeft(H);
        C.setRight(G);
        C.setLeft(F);
        pre(A);
        System.out.println("----------------");
        mid(A);
        System.out.println("----------");
        hou(A);
    }
}
