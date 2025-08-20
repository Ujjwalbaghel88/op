package Tree;

import java.util.ArrayList;



	public class LevelOrderTraversing 
	{
	    int data;
	    LevelOrderTraversing left, right;

	    // Constructor
	    LevelOrderTraversing(int value) 
	    {
	        data = value;
	        left = right = null;
	    }
	
	
//	class Main
//	{

	    // Recursive function for level order traversal
	    static void levelOrderRec(LevelOrderTraversing root, int level, ArrayList<ArrayList<Integer>> res) 
	      {
	        if (root == null) return;

	        if (res.size() <= level) 
	            res.add(new ArrayList<>());

	        res.get(level).add(root.data);

	        levelOrderRec(root.left, level + 1, res);
	        levelOrderRec(root.right, level + 1, res);
	    }

	    // Level order traversal function
	    static ArrayList<ArrayList<Integer>> levelOrder(LevelOrderTraversing root) 
	   {
	        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
	        levelOrderRec(root, 0, res);
	        return res;
	    }

	    public static void main(String[] args) 
	     {
	        // Create binary tree (only 3 levels)
	        //      1
	        //     / \
	        //    3   2
	        //       /
	        //      4
	        LevelOrderTraversing root = new LevelOrderTraversing(1);
	        root.left = new LevelOrderTraversing(3);
	        root.right = new LevelOrderTraversing(2);
	        root.right.left = new LevelOrderTraversing(4); // Only up to level 2

	        // Perform level order traversal
	        ArrayList<ArrayList<Integer>> res = levelOrder(root);

	        // Print the result
	        for (ArrayList<Integer> level : res) 
	        {
	            for (int data : level) 
	            {
	                System.out.print(data + " ");
	            }
	        }
	     }
	}
	

