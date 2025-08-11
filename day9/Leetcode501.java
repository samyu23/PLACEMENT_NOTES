/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<Integer> list=new ArrayList<>();
    List<Integer> res=new ArrayList<>();
    int[] arr=new int[1];
    public int[] findMode(TreeNode root) {
        if(root.left==null && root.right==null){
            arr[0]=root.val;
            return arr;
        }
        check(root);
        int cnt=0,modecnt=0;
        int prev=list.get(0),flag=0;
        for(int i:list){
            if(flag==0){
                flag=1;
                continue;
            }
            if(prev==i){
                cnt++
            }
            if(prev!=i){
                modecnt=cnt;
                
            }
        }
        return ans;
    }
    public void check(TreeNode root){
        if(root==null || (root.right==null && root.left==null)) return;
        check(root.left);
        list.add(root.val);
        check(root.right);
    }
    public void empty(TreeNode root){
        if(root==null) return;
        empty(root.right);
        if(!list.contains(root.val)) list.add(root.val);
        empty(root.left);
    }
}