package Pretice.Tree;

public class TreeInsert {
    /*
前序便利,当前节点->左节点->右节点
 */
    public static void pre(TreeNode cur){
        if (cur==null){
            return;
        }
        System.out.println(cur.getDate());
        pre(cur.getLeft());
        pre(cur.getRight());
    }
   public static TreeNode root;
    public static void insert(int data){
        if (root ==null){
            root =new TreeNode(data);
            return;
        }
        TreeNode temp= root;
        while (temp!=null){
            if (data>temp.getDate()){
                if (temp.getRight()==null){
                    temp.setRight(new TreeNode(data));
                    break;
                }
                temp=temp.getRight();
            }else {
                if (temp.getLeft()==null){
                    temp.setLeft(new TreeNode(data));
                    break;
                }
                temp=temp.getLeft();
            }
        }
    }
    public static void main(String[] args) {
        int []arr=new int[]{50,80,160,260,290,333,122,14,35,85};
        for (int i = 0; i < arr.length; i++) {
          insert(arr[i]);
        }
        pre(root);
    }
}
