package arraylist;

import java.util.ArrayList;

public class Main
{


	public static  void main(String[] args) 
	{
		
		// TODO Auto-generated method stub
		ArrayList al = new ArrayList();
		al.add(10);// oth index
//		al.add(null);//1st index
//		al.add(null);//2st index
		
		al.add(3,12);
		for(Object val: al)
		{
			System.out.println(val+" ");
		}

	}

}
