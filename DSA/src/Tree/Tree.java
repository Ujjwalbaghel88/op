package Tree;

public class Tree 
{
	public static class Node
	{
		int data;
		LevelOrderTraversing left;
		LevelOrderTraversing right;
		public Node(int data)
		{
			this.data = data;
			left = null;
			right = null;
		}
	}
	
	
	public static void main(String[] args)
	{
		
		LevelOrderTraversing root = new LevelOrderTraversing(7);
		root.left = new LevelOrderTraversing(5);
		root.right = new LevelOrderTraversing(12);
		
		root.left.left = new LevelOrderTraversing(3);
		root.left.right = new LevelOrderTraversing(6);
		root.left.left = new LevelOrderTraversing(9);
		root.left.right = new LevelOrderTraversing(15);
		
		root.left.left.left = new LevelOrderTraversing(1);
		root.left.right.right = new LevelOrderTraversing(4);
		root.right.left = new LevelOrderTraversing(9);
		root.right.left.left = new LevelOrderTraversing(8);
		root.right.left.right = new LevelOrderTraversing(10);
		
		root.right.right.left = new LevelOrderTraversing(13);
		root.right.right.right = new LevelOrderTraversing(17);
	
	}

}


