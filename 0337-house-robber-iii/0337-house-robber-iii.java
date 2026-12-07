class Solution {
    public int rob(TreeNode root) {
        HashMap<TreeNode, Integer> dp = new HashMap<>();
        return solve(root, dp);
    }

    public int solve(TreeNode root, HashMap<TreeNode, Integer> dp) {
        if (root == null) return 0;

        if (dp.containsKey(root))
            return dp.get(root);

        int pick = root.val;

        if (root.left != null) {
            pick += solve(root.left.left, dp);
            pick += solve(root.left.right, dp);
        }

        if (root.right != null) {
            pick += solve(root.right.left, dp);
            pick += solve(root.right.right, dp);
        }

        int notPick = solve(root.left, dp) 
                    + solve(root.right, dp);

        dp.put(root, Math.max(pick, notPick));

        return dp.get(root);
    }
}