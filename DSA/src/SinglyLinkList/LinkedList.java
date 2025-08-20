package SinglyLinkList;

public class LinkedList 

	{
		public static class Node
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
		
		public void updatValue(int oldValue, int newValue)
		{
			 Node current = head;
		        boolean found = false;

		        while (current != null)
		        {
		            if (current.data == oldValue) 
		            {
		                current.data = newValue;
		                found = true;
		                break;
		            }
		            current = current.next;
		        }

		        if (!found) 
		        {
		            System.out.println("Value not found.");
		        }
			
		}
		
		// 6. search value
		public boolean searchValue(int key)
		{
			 Node current = head;
		        while (current != null) 
		        {
		            if (current.data == key) return true;
		            current = current.next;
		        }
		        return false;
		}
		
		 // 7. Length of the list
	    public int length() 
	    {
	        int count = 0;
	        Node current = head;

	        while (current != null) 
	        {
	            count++;
	            current = current.next;
	        }

	        return count;
	    }
		
		//8 print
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
		  // 8. Reverse the list
	    public void reverse()
	    {
	        Node prev = null;
	        Node current = head;
	        tail = head;

	        while (current != null)
	        {
	            Node nextNode = current.next;
	            current.next = prev;
	            prev = current;
	            current = nextNode;
	        }

	        head = prev;
	    }
	    // 9. Find middle element
	    public void printMiddle() 
	    {
	        if (head == null)
	        {
	            System.out.println("List is empty.");
	            return;
	        }

	        Node slow = head;
	        Node fast = head;

	        while (fast != null && fast.next != null)
	        {
	            slow = slow.next;
	            fast = fast.next.next;
	        }

	        System.out.println("Middle element: " + slow.data);
	    }

	    // 10. Sort the list (Bubble Sort)
	    public void sort()
	    {
	        if (head == null || head.next == null) return;

	        Node i, j;
	        for (i = head; i != null; i = i.next) 
	        {
	            for (j = head; j.next != null; j = j.next) 
	            {
	                if (j.data > j.next.data)
	                {
	                    int temp = j.data;
	                    j.data = j.next.data;
	                    j.next.data = temp;
	                }
	            }
	        }
	    }

	    // 11. Print the list
	    public void printList() 
	    {
	        if (head == null) 
	        {
	            System.out.println("List is empty.");
	            return;
	        }

	        Node temp = head;
	        while (temp != null) 
	        {
	            System.out.print(temp.data + " -> ");
	            temp = temp.next;
	        }

	        System.out.println("null");
	    }
		public static void main(String[] args) 
		{
//			LinkedList list = new LinkedList();
//			list.insertAtBegining(10);
//			list.insertAtBegining(20);
//			list.insertAtBegining(30);
//			list.insertAtEnd(40);
//			list.insertAtPosition(2,25);
//			list.print();
//			list.deleteByValue(25);
//			System.out.println();
//			list.print();
			
			
			LinkedList list = new LinkedList();

	        // Insert elements
	        list.insertAtEnd(30);
	        list.insertAtEnd(10);
	        list.insertAtEnd(50);
	        list.insertAtBegining(5);
	        list.insertAtPosition(2, 20);

	        System.out.println("Original List:");
	        list.print();

	        // Delete a node
	        list.deleteByValue(10);
	        System.out.println("After deleting 10:");
	        list.print();

			 // Update a node
	        list.updatValue(50, 55);
	        System.out.println("After updating 50 to 55:");
	        list.print();
	        
	        // Update a node
	        list.updatValue(50, 55);
	        System.out.println("After updating 50 to 55:");
	        list.print();

	        // Search
	        System.out.println("Search 20: " + (list.searchValue(20) ? "Found" : "Not Found"));

	        // Length
	        System.out.println("Length of list: " + list.length());

	        // Middle element
	        list.printMiddle();

	        // Reverse
	        list.reverse();
	        System.out.println("After reversing:");
	        list.printList();

	        // Sort
	        list.sort();
	        System.out.println("After sorting:");
	        list.printList();
				
			
		}
		
	}


