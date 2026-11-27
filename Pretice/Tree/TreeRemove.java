package Pretice.Tree;

import static Pretice.Tree.TreeInsert.pre;
import static Pretice.Tree.TreeInsert.root;
public class TreeRemove {
    private static void remove(int data) {
        TreeNode node = root;
        TreeNode parent = null;
        //  查找要删除的节点node，记录其父节点parent
        while (node!=null && node.getDate()!=data){
            parent=node;
            if (data> node.getDate()){
                node=node.getRight();
            }else{
                node=node.getLeft();
            }
        }
        // 没找到目标节点直接返回
        if (node==null){
            return;
        }
        //  情况：待删节点同时有左右子树，找右子树最小后继
        //最小后继就是指的是右子树的最小值
        if (node.getLeft()!=null && node.getRight()!=null){
            TreeNode minNode=node.getRight();//为什么要初始化为右边，因为不可能是左边啊，如果是左边，那不就成了最小值
            TreeNode minParent=node;
            while (minNode.getLeft()!=null){
                minParent=minNode;
                minNode=minNode.getLeft();
            }
            node.setData(minNode.getData());
            node=minNode;
            parent=minParent;
        }
        TreeNode child=null;
        //到这里已经node已经不会同时有左子树和右子树了
        if (node.getLeft()!=null){
            child=node.getLeft();//左子树不为空，左子树为child
        }else {
            child=node.getRight();//右子树不为空，右子树为child
        }
        if (parent==null){
            root=child;
        } else if (parent.getLeft()==node){
            parent.setLeft(child);
        }else {
            parent.setRight(child);
        }
    }
    public static void main(String[] args) {
        pre(root);
        remove(80);
        System.out.println("-------------------------");
        pre(root);
    }
}
