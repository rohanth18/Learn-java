public class TreeSolutions 
{
    public static void main(String[] args) 
    {
        TreeNode root = createBinaryTree();

        //treeTraversals(root);

        /* int NodeCount = getCountOfNodes(root);
        System.out.println("Count of Nodes = "+NodeCount); */

        /* int NodeCount = getCountOfNodesBadCode(root);
        System.out.println("Count of Nodes = "+NodeCount); */

        System.out.println(isKeyPresentInTree(root, 70));
        
    }

    public static void treeTraversals(TreeNode root)
    {
        //TreeNode root = createBinaryTree();
        //System.out.println(root);It will print address of root node
        //System.out.println();

        System.out.println("InOrder traversal");
        inOrderPrintTree(root);
        

        System.out.println("\nPreOrder traversal");
        preOrderPrintTree(root);
        

        System.out.println("\nPostOrder traversal");
        postOrderPrintTree(root);
    }
    
    public static TreeNode createBinaryTree()
    {
        TreeNode root = new TreeNode(10);
        
        //Children of root node - 1st gen
        root.left = new TreeNode(20);
        root.right = new TreeNode(30);

        //Children of first child of root node - 2nd gen
        //Children of root left child
        root.left.left = new TreeNode(40);
        root.left.right = new TreeNode(50);
        
        //Children of root right child
        root.right.left = new TreeNode(60);
        root.right.right = new TreeNode(70);

        return root;
    }

    public static void printTreeBadCode(TreeNode root)
    {
        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.right.left.data);
        System.out.println(root.right.right.data);
    }

    public static void preOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;

        System.out.print(" "+root.data);

        preOrderPrintTree(root.left);
        preOrderPrintTree(root.right);
    }

    public static void postOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;        

        postOrderPrintTree(root.left);
        postOrderPrintTree(root.right);
        System.out.print(" "+root.data);
    }

    public static void inOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return;        

        inOrderPrintTree(root.left);
        System.out.print(" "+root.data);
        inOrderPrintTree(root.right);
    }

    public static int getCountOfNodes(TreeNode root)
    {
        if(root == null)
            return 0;

        int getCountOfLeftNodes = getCountOfNodes(root.left);
        int getCountOfRightNodes = getCountOfNodes(root.right);

        int mySelfCount = 1;
        int TotalCount = mySelfCount + getCountOfLeftNodes + getCountOfRightNodes;

        return TotalCount;
    }

    public static int getCountOfNodesBadCode(TreeNode root)
    {
        if(root == null) return 0;
        return getCountOfNodesBadCode(root.left) + getCountOfNodesBadCode(root.right) + 1;
    }

    public static boolean isKeyPresentInTree(TreeNode root,int key)
    {
        if(root == null)
            return false;

        if(root.data == key)
        {
            return true;
        }

        boolean leftTree = isKeyPresentInTree(root.left, key);
        boolean rightTree = isKeyPresentInTree(root.right, key);

        return leftTree || rightTree;
    }

    public static int getMaxValueInTree(TreeNode root)
    {

    }
}
