package StringSheetOne;


public class Main 
{
	
	public static void q1(String str)
	{
		System.out.println("Q1");
		System.out.println(str.length());
	}

	public static void q2(String str)
	{
		System.out.println("Q2");
		System.out.println(str.toUpperCase());
	}	
	public static void q3(String str)
	{
		System.out.println("Q3");
		System.out.println(str.toLowerCase());
		
	}
	
	public static void q4(String str)
	{
		System.out.println("Q4");
		char c[]=  str.toCharArray();
		int starindex =0;
		int lastindex = c.length-1;
		while(starindex<lastindex)
		{
			char temp  = c[starindex];
			c[starindex]= c[lastindex];
			c[lastindex]= temp;
			starindex++;
			lastindex--;
		}
		String  reverString = new String (c);
		System.out.println(reverString);
		System.out.println();
	
	}
	
	public static void q5(String str)
	{
		System.out.println("Q5");
		System.out.println(str.substring(0,5));
		
	}
	public static void q6(String str)
	{
		System.out.println("Q6");
		
		System.out.println(str.trim());
	}
	
	public static void q7()
	{
		System.out.println("Q7");
		String str= "Hello";
		String str1=str.concat("World");
		System.out.println(str1);
		
	}
	public static void q8()
	{
		System.out.println("Q8");
		String str= "Java";
		char oldChar = 'a';
		char newChar = 'o';
		String str1= str.replace(oldChar ,newChar);
				
		System.out.println(str1);
		
	}
	public static void q9()
	{
		System.out.println("Q9");
		String str = "";
		boolean isEmpty = str.isEmpty();
		System.out.println(isEmpty);
	}
	public static void q10()
	{
		System.out.println("Q10");
		String str = "Java";
		String str1="java";
		boolean equal =str.equals(str1);
		System.out.println(equal);
	}
	public static void q11()
	{
		System.out.println("Q11");
		String ghString ="Abhay";
		System.out.println(ghString.charAt(3));
		
	}
	
	public static void q13()
	{
		System.out.println("Q13");
	  	String input = "Programming";
        StringBuilder sb = new StringBuilder(input);
        sb.reverse();
        System.out.println(sb.toString());
	}
	
	public static void q12()
	{
		System.out.println("Q12");
		String qweString= "Hello";
		StringBuffer sBuffer = new StringBuffer("Hello");
		sBuffer.append("World");
		System.out.println(sBuffer.toString());
		
		
	}

	public static void q14()
	{
		System.out.println("Q14");
		 String str1 = "Java";
        String str2 = "java";
        boolean areEqual = str1.equalsIgnoreCase(str2);
        System.out.println( areEqual);
		
	}
	 
	public static void q15()
	{
		System.out.println("Q15");
        String mainString = "Java Programming";
        String subString = "Prog";
        boolean result = mainString.contains(subString);
        System.out.println( result);
		
	}
	
		public static void main(String[] args)
	{
		String str="Java Programming";
		q1(str);
		q2(str);
		q3(str);
		q4("hello");
		q5("HelloWorld");
		q6(" java ");
	    q7();
	    q8();
	    q9();
	    q10();
	    q11();
	    q12();
	    q13();
	    q14();
        q15();
	    

	}

}
