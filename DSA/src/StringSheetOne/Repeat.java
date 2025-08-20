package StringSheetOne;

public class Repeat 
{
	
	public static void q1()
	{
		String str = "Java Programming";
		System.out.println(str.length());
	}
	public static void q2()
	{
		String str = "Java Programmig";
		System.out.println(str.toUpperCase());	
	}
	public static void q3() 
	{
		String str= "Java Programming";
		System.out.println(str.toLowerCase());
	
	}
	public static void q5()
	{
		String str ="HelloWorld";
		System.out.println(str.substring(0,5));
		String str1= " HelloWorld";
		System.out.println(str1.trim());
		String str2="Hello";
		String str3 = str2.concat("World");
		System.out.println(str3);
		String string="Java";
		char oldChar= 'a';
		char newChar='o';
		System.out.println(string.replace(oldChar, newChar));
		String string2="";
		boolean check=string2.isEmpty();
		System.out.println(check);
		String string3="Java";
		String string4="java";
		 boolean equal= string3.equals(string4);
		 System.out.println(equal);
		
	}

	public static void main(String[] args) 
	{
		q1();
		q2();
		q3();
        q5();
	}

}
