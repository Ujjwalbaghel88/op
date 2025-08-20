package Linklisted;

public class LinkedList 

	{
		static class Node
		{
			int data ;
			Node next = null;
			
			public Node(int data) 
			{
				this.data = data;
			}
		}
		
		Node head = null;
		Node tail = null;
		
		
		// 1. insert at end
		
		public void insertAtEnd(int data)
		{
			Node newNode  = new Node(data);
			if(head==null)
			{
				head =tail=newNode;
			}
			else 
			{
				tail.next = newNode;
				tail = newNode;
				
			}
					
		}
		
		// 2. insert at begining
		public void insertAtBegining(int data)
		{
			Node newNode  = new Node(data);
			if(head == null)
			{
				head = tail = newNode;
			}
			else 
			{
				newNode.next = head;
				head = newNode;
			}
			
		}
		
		// insertAtPosition
		
		public void insertAtPosition(int pos , int data)
		{
			Node newNode = new Node(data);
			if(pos<0)
			{
				System.out.println("invalid position: ");
				return;
			}
			if(pos==0)
			{
				insertAtBegining(data);
				return;
			}
			
			Node current = head;
			int count = 0 ; 
			while(current!=null && count<pos-1) 
			{
				
				current = current.next;
				count++;
				
			}
			
			if(current == null)
			{
				System.out.println("position is out of bound");
				return;
			}
			
			
			newNode.next = current.next;
			current.next = newNode;
			
			if(newNode.next == null)
			{
				tail = newNode;
			}
			
		}
		
		// 4. delete by value
		public void deleteByValue(int value)
		{
			if(head==null)
			{
				System.out.println("list is empty");
				return;
			}
			
			if(head.data==value)
			{
				head= head.next;
				if(head==null)
				{
					tail = null;
				}
			}
			
			Node current = head;
			while(current.next!=null && current.next.data != value)
			{
				current = current.next;
				
			}
			
			if(current.next == null)
			{
				System.out.println("data not found");
			}
			else 
			{
				current.next = current.next.next;
				if(current.next == null)
				{
					tail = current;
				}
				
			}
			
			
			
			
		}
		
		
		// 5. update value
		
		public void updatValue()
		{
			
		}
		
		// 6. search value
		public void searchValue()
		{
			
		}
		
		// 7. lengthofLl
		
		
		
		// print
		public void print()
		{
			
			if(head==null)
			{
				System.out.println("list is empty");
				return;
			}
			
			
			Node current = head;
			while(current!=null)
			{
				System.out.print(current.data +" ->");
				current = current.next;
			}
			System.out.print("null");
			
		}
		
		public static void main(String[] args) 
		{
			LinkedList list = new LinkedList();
			list.insertAtBegining(10);
			list.insertAtBegining(20);
			list.insertAtBegining(30);
			list.insertAtEnd(40);
			list.insertAtPosition(2,25);
			list.print();
			list.deleteByValue(25);
			System.out.println();
			list.print();
				
			
		}
		
	}


