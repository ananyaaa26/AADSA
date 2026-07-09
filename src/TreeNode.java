import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val){
        this.val = val;
    }

    public static List<Integer> postOrder(TreeNode root){
        List<Integer> list = new ArrayList<>();
        if(root == null) return list;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while(!stack.isEmpty()){
            TreeNode curr = stack.pop();
            list.add(curr.val);
            if(curr.left != null) stack.push(curr.left);
            if(curr.right != null) stack.push(curr.right);
        }
        Collections.reverse(list);
        return list;
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        TreeNode one = new TreeNode(2);
        TreeNode two = new TreeNode(6);
        TreeNode three = new TreeNode(3);
        TreeNode four = new TreeNode(7);
        TreeNode five = new TreeNode(8);
        TreeNode six = new TreeNode(1);
        root.left = one;
        root.right = two;
        one.left = three;
        one.right = four;
        two.left = five;
        two.left = six;

        List<Integer> list = new ArrayList<>();
        list = postOrder(root);
        for(int i = 0; i < list.size(); i++)
            System.out.print(list.get(i));
    }


}
