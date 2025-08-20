package Linklisted;

import java.awt.print.Printable;
import java.lang.classfile.components.ClassPrinter.Node;

import javax.management.relation.InvalidRelationIdException;

public class Sll
{
	static class Node
	{
    	 int data ;
    	 Node next=null;
    	 public Node(int data)
    	 {
			this.data=data;
    	 }
		
	}

	Node headNode;
	Node tailNode;
	public void insertAtEnd(int data)
	{
		Node newNode=new Node(data);
		if(headNode==null)
		{
			headNode= tailNode=newNode;
		}
		else 
		{
			tailNode.next=newNode;
			tailNode=newNode;
			
		}
	}

	public  void print() 
	{
		Node tempNode=headNode;
		if(tempNode==null)
		{
			System.out.println(" List is empty");
			return;
		}
		while (tempNode!=null)
		{
			System.out.println(tempNode.data+"->");
			tempNode = tempNode.next;
		}
		System.out.println();
	}
	
	
	public void insertAtBegining(int data)
	{
		Node newNode=new Node(data);
		if(headNode==null)
		{
			headNode= tailNode=newNode;
		}
		else 
		{
			newNode.next=headNode;
			headNode = newNode;
			
		}
	}

	public static void main(String[] args)
	{
//		Node n1 = new Node(10);
//		Node n2 = new Node(20);
//		Node n3 = new Node(30);
//	   n1.next=n2;
//	   n2.next=n3;
		
		Sll liSll=new Sll();
		//Node n1 = new Node(10);
//		System.out.println(s1.headNode);
//		System.out.println(s1.tailNode);
		liSll.insertAtEnd(10);
		liSll.insertAtEnd(20);
		liSll.insertAtBegining(90);
		liSll.print();
			
		
		
	   
		

	}

}
