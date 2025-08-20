package String;

public class Main 
{

	public static void main(String[] args) 
	{
		//String is a inmutual
		String nameString = "Pranay";
		String nameString1 = new String("Joy");
		System.out.println(nameString);
		System.out.println(nameString1);
		
// Memory Management in String
		
		String s1 ="ricr";
		String s2 = "RICR";
		System.out.println(s1==s2);// false because double equal reference(s1,s2) ko foloow karta hai
		System.out.println(s1.equals(s2));//false
	    String s3= "Ujjwal";
	    String s4 = "Ujjwal";
	    System.out.println(s3==s4);// true 
	    
	    String s5= "R1";
	    String s6= "R1";
	    System.out.println(s5.equals(s6));
	    System.out.println(s5==s6);
	    
	    StringBuilder s7= new StringBuilder("r2");
	    StringBuilder s8 = new StringBuilder("r2");
	    System.out.println(s7.equals(s8));
	    System.out.println(s7==s8  );
	    
	    String name = "Raj";
	    String s11 = name.concat("Das");
	    System.out.println(name==s11);// false
	    
//	 StringBuilder its a mutable 
	    
	    StringBuilder q1= new StringBuilder("orja");
	    StringBuilder q2= q1.append("Dass");
	    System.out.println(q1==q2);// 
	    
	}

}
