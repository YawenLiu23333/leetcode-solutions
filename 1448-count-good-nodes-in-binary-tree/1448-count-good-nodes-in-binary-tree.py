# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def goodNodes(self, root: TreeNode) -> int:
        res = 0
        def dfs(root, good):
            nonlocal res

            if not root:
                return

            if root.val >= good:
                res += 1
                good = root.val

            dfs(root.left, good)
            dfs(root.right, good)
        
        dfs(root, float('-inf'))
        return res
