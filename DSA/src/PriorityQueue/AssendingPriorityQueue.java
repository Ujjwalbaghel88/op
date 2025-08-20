package PriorityQueue;

import java.awt.JobAttributes.MultipleDocumentHandlingType;
import java.lang.classfile.instruction.BranchInstruction;
import java.security.DrbgParameters.Capability;
import java.util.concurrent.ForkJoinPool;

import javax.naming.NoInitialContextException;

public class AssendingPriorityQueue 
{
	
	private int MAX;
	private  int []arr;
	private int nitems;
	private int i;
    
	
	public AssendingPriorityQueue(int capacity)
	{
		MAX = capacity;
		nitems=0;
		arr=new int [MAX];
		
	}
	
	// IsFull
	public boolean isFull()
	{
		return nitems== MAX;
	}
	// IsEmpty
	public boolean isEmpty()
	{
		return nitems==0;
	}
	
	
	
	// enqueue method
	public void enqueue(int value)
	{
		if(isFull())
	{
		System.out.println("queue is full cant insert " + value);
		return;
	}
		// first insertion 
		if(isEmpty())
		{
			arr[0]=value;
			
			
			
		}
		else
		{
			for(i=nitems-1 ; i>=0 ; i--)
			{
				if(value < arr [i])
				{
					arr[i+1]=arr[i];
				}
				else
				{
					break;
				}
			}
			arr[i+1]= value;
		}
		nitems++;
		
	}
	public int dequeuwe()
	{
		if(isEmpty())
		{
			System.out.println("priority queue is empty");
			return -1;
		}
	
	int highestpriority = arr [0];
    for(int i1=0; i<nitems; i++)
    {
    	   arr[i]= arr [i+1];
    }
    nitems--;
    return highestpriority;
	}
	
	public void printQueue()
	{
		if(isEmpty())
		{
			System.out.println("priority queue is empty ");
			return;
		}
		else
		{
			System.out.println("priority queuq in assending");
			for(i=0;i<nitems-1;i++)
			{
				System.out.println(arr[i]+" ");
				
			}
		}
	}
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		AssendingPriorityQueue pq =new AssendingPriorityQueue(5);
		pq.enqueue(20);
		pq.enqueue(15);
		pq.enqueue(30);
		pq.enqueue(10);
		pq.enqueue(25);
		pq.printQueue();
		pq.dequeuwe();
		System.out.println();
		

	}

}
