package CircularLinklist;

import java.net.URLClassLoader;
import java.util.LinkedList;

import SinglyLinkList.LinkedList.Node;

public class Main 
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
	

	public void insertAtEnd(int data)
	{
		Node newNode  = new Node(data);
		if(head==null)
		{
			head =tail=newNode;
			tail.next=head;
		}
		else 
		{
			tail.next = newNode;
			tail = newNode;
			tail.next=head;
			
		}
				
	}

	// 2. insert at begining
			public void insertAtBegining(int data)
			{
				Node newNode  = new Node(data);
				if(head == null)
				{
					head = tail = newNode;
					tail.next=head;
				}
				else 
				{
					newNode.next = head;
					head = newNode;
					tail.next=head;
				}
				
				
			}
			
			//3 insertAtPosition
			
			public void insertAtPosition(int pos , int data)
			{
				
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
				
				Node newNode = new Node(data);
				Node current = head;
				int count = 0 ; 
				while(current.next!=head && count<pos-1) //count is only forward 3 ,3 ke aage nahi
				{
					
					current = current.next;
					count++;
					
				}
				
				if(count!=pos-1)
				{
					System.out.println("position is out of bound");
					return;
				}
				
				
				newNode.next = current.next;
				current.next = newNode;
				
				if(current == tail)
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
					
					if(head==tail)
					{
						head=tail = null;
					}
					else
					{
						head=head.next;
						tail.next=head;
						
					}
					return;
				}
				
				Node current = head;
				
				while(current.next!=head && current.next.data != value)
				{
					current = current.next;
					
				}
				
				if(current.next == head)
				{
					System.out.println("data not found");
				}
				else 
				{
					
					if(current.next == tail)
					{
						tail = current;
						
					}
					current.next = current.next.next;
					
				}
				
				
				
				
			}
			

			// 5. update value
			
			 public void update(int oldValue, int newValue)
	    {
	        if (head == null) 
	        {
	        	return;
	        }

	        Node current = head;
	        boolean found = false;

	        while (true) 
	        {
	            if (current.data == oldValue) 
	            {
	                current.data = newValue;
	                found = true;
	                break;
	            }
	            current = current.next;
	            if (current == head) 
	            {
	            	break;
	            }
	        }

	        if (!found)
	        {
	            System.out.println("Value not found.");
	        }
	  }
			 
			 // 6. Search
	    public boolean search(int key)
	    {
	        if (head == null) 
	        {
	        	return false;
	        }

	        Node current = head;

	        while (true)
	        {
	            if (current.data == key) 
	            {
	            	return true;
	            }
	            current = current.next;
	            if (current == head)
	            {
	            	 break;
	            }
	        }

	        return false;
	    }

	    // 7. Length
	    public int length() 
	    {
	        if (head == null) 
	        {
	        	return 0;
	        }

	        int count = 0;
	        Node current = head;

	        while (true) 
	        {
	            count++;
	            current = current.next;
	            if (current == head) 
	            {
	            	break;
	            }
	        }

	        return count;
	    }

	 // 8. Reverse
	    public void reverse() 
	    {
	        if (head == null || head.next == head) 
	        {
	        	return;

	        }
	        Node prev = tail;
	        Node current = head;
	        Node next;

	        while (true) 
	        {
	            next = current.next;
	            current.next = prev;
	            prev = current;
	            current = next;
	            if (current == head)
	            {
	            	 break;
	            }
	        }

	        tail = head;
	        head = prev;
	        tail.next = head;
	    }
			 
	    
	    

    // 9. Find middle
    public void printMiddle()
    {
        if (head == null) 
        {
            System.out.println("List is empty.");
            return;
        }

        Node slow = head, fast = head;

        while (fast.next != head && fast.next.next != head) 
        {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle element: " + slow.data);
	    }
   
		
    

    // 10. Sort using Bubble Sort with for loops
    public void sort()
    {
        if (head == null || head.next == head) return;

        Node endMarker = null;

        for (Node i = head; i.next != endMarker; i = i.next) 
        {
            Node j = head;

            while (j.next != head && j.next != endMarker) 
            {
                if (j.data > j.next.data)
                {
                	
                	
                    int temp = j.data;
                    j.data = j.next.data;
                    j.next.data = temp;
                }
                j = j.next;
            }

            endMarker = j;
        }
    }
    
    // 11. Print list
    public void printList() 
    {
        if (head == null) 
        {
            System.out.println("List is empty.");
            return;
        }

        Node current = head;

        while (true) 
        {
            System.out.print(current.data + " -> ");
            current = current.next;
            if (current == head) break;
        }

        System.out.println("(head)");
    }
	 
			 
	public static void main(String[] args) 
	{
	  Main list=new Main();
//	  lisMain.insertAtEnd(10);
//	  lisMain.insertAtBegining(20);
//	  lisMain.insertAtPosition(0, 0);
//	  
	  
		
		
	  list.insertAtEnd(30);
      list.insertAtEnd(10);
      list.insertAtEnd(50);
      list.insertAtBegining(5);
      list.insertAtPosition(2, 20);

      System.out.println("Original List:");
      list.printList();
      
      list.deleteByValue(10);
      System.out.println("After deleting 10:");
      list.printList();

      list.update(50, 55);
      System.out.println("After updating 50 to 55:");
      list.printList();

      System.out.println("Search 20: " + (list.search(20) ? "Found" : "Not Found"));
      System.out.println("Length of list: " + list.length());

      list.printMiddle();

      list.reverse();
      System.out.println("After reversing:");
      list.printList();

      list.sort();
      System.out.println("After sorting:");
      list.printList();
	}



}
