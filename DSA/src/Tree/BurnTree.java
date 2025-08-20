package Tree;
import java.util.*;
public class BurnTree 
{
	static class Node 
	{
	    int data;
	    Node left, right;
	    Node(int value) 
	    {
	        data = value;
	        left = right = null;
	    }
	}
	
	public static Node bfsToMapParent(Node root,Map<Node, Node>parentMap,int target)
	{
		Queue<Node>q=new LinkedList<>();
		q.add(root);
		Node targetNode=null;
		while (!q.isEmpty()) 
		{
		   Node curr=q.poll();
		   if (curr.data==target)
		   {
			targetNode=curr;
		  }
		   if (curr.left!=null)
		   {
			 parentMap.put(curr.left, curr);
			 q.add(curr.left);
		   }
		   if (curr.right!=null)
		   {
			 parentMap.put(curr.right, curr);
			 q.add(curr.right);
		   }
		}
		return targetNode;
	}
	public static int burnTree(Node targetNode,Map<Node, Node>parentMap) 
	{
		Queue<Node> q=new LinkedList();
		
		Map<Node,Boolean> Visited=new HashMap();
		q.add(targetNode);
		Visited.put(targetNode, true);
		int time=0;
		while (!q.isEmpty())
		{
			int size=q.size();
             boolean falag= false;
             for(int i=0;i<size;i++)
             {
			 Node curr=q.poll();
			if (curr.left!=null&&Visited.get(curr.left)==null)
			{
				falag=true;
				Visited.put(curr.left, true);
				q.add(curr.left);
			}
			if (curr.right!=null&& Visited.get(curr.right)==null)
			{
				falag=true;
				Visited.put(curr.right, true);
				q.add(curr.right);
			}
			//parent neighbor
			if (parentMap.get(curr)!=null&&Visited.get(parentMap.get(curr))==null) 
			{
			    falag =true;
			    Visited.put(parentMap.get( curr), true);
			    q.add(parentMap.get(curr));
			    
			}
          }	
			if (falag) 
			{
				time++;
			}
			
			
		}
		return time;
	}
	
	public static int minTime(Node root,int target)
	{
		Map<Node, Node>parentMap=new HashMap();
	    Node tragetNode=bfsToMapParent(root,parentMap,target);
	    return burnTree(tragetNode,parentMap);
	}
	public static void main(String[] args)
	{
	  	Node root=new Node(1);
	  	root.left=new Node(2);
	  	root.right=new Node(5);
	  	root.left.left=new Node(3);
	  	root.left.right=new Node(4);
	  	root.right.left=new Node(6);
	  	root.right.right=new Node(7);
	  	root.left.right.right=new Node(8);
	  	root.left.right.right.left=new Node(9);
	  	root.left.right.right.right=new Node(10);
	  	System.out.println("Minumume time to burn tree = "+minTime(root, 8));
	}

}
