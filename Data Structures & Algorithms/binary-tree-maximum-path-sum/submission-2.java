class Solution {
    
    int maxsum = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {

        maxpath(root);
        
        return maxsum;
    }

    public int maxpath(TreeNode root){

        if(root == null){
            return 0;
        }

        int left = Math.max(maxpath(root.left), 0);
        int right = Math.max(maxpath(root.right), 0);

        int total = left + right + root.val;

        maxsum = Math.max(maxsum, total);

         return Math.max(left, right) + root.val;

    }
}
