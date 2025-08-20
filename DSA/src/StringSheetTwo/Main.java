package StringSheetTwo;

import java.lang.classfile.ClassTransform;
import java.util.Arrays;

import javax.security.auth.callback.ConfirmationCallback;

public class Main 
{

	public static void q1()
	{
		
	    String str = "Java,is,fun";
	    String newstr[]= str.split(",");
	    for (String val: newstr)
	    {
	    	System.out.println(val);
	    }
	   

	
	}
	public static void q2()
	{
		String str = "John,David,Michael,Robert";
		String str1[]=str.split(",");
		for(String val: str1)
		{
		
			System.out.println(val);
		}
	}
	public static void q3()
	{
		String str = "A|B|||C|"; 
		String str1[]=str.split("\\|",-1);
		for(String val: str1)
		{
			System.out.println(val);
		}
		
	}
	public static void q4()
	{
		String str =  "Java-is-a-popular-language"; 
		String str1[]= str.split("-", 3);
		for(String val: str1)
		{
			System.out.println(val);
		}
		
	}
	public static void q5()
{
//		String str=  "....i.like.this.program.very.much.....";
//		//String string[]=str.split("\\.", -1);
//		str=str.replaceAll("^\\.+|\\.+$", "");
//		str=(str.replaceAll("\\.+"," "));
//		StringBuilder sBuilder= new StringBuilder(str);
//		//System.out.println(sBuilder.reverse());
//		System.out.println(str);
	
}

//	public static void q6() 
//	{
//		String str = "JAVA-123!";		
//		str=str.toLowerCase();
//		System.out.println(str);
//		for(int i =0 ; i<str.length(); i++)
//		{
//			Character val = str.charAt(i);
//			if(val.isDigit(str.charAt(i)))
//			{
//				if(k=='a'|| k=='e' || k=='i' || k=='o'|| k=='u') 
//				{
//					vowel++;
//				}
//				else 
//				{
//					
//				}
//				
//			}
//		}
//		
	
	
	public static void q6()
	{
		String str = "JAVA-123!";
		
		str= str.toLowerCase();
		int vowel=0;
		int consonant=0;
		for(int i=0; i<str.length();i++)
		{
			char k = str.charAt(i);
			Character val = k;
			if (val.isLetter(k))
			{
				if (k=='a'||k=='e'||k=='i'||k=='o'||k=='u')
				{
					vowel++;
				}
				else
				{
					consonant++;
				}
			}
			
		}
		System.out.println(vowel+" " + consonant);
	}
//	public static void q7()
//	
//	{
//		System.out.println("Q7");
//		String arr[]= {"apple", "ape", "april" ,"apex"};
//		String result ="";
//		
//		for(int i=0 ; i<arr.length-1 ; i++)
//		{
//			if(arr[i].charAt(i)==arr[i+1].charAt(i))
//			{
//				result +=arr[i].charAt(i);
//			}
//		}
//			
//		System.out.println(result);
//		
//	}

	
//	public static String q7(String arr[]) 
//	{
//		
//		StringBuilder result = new StringBuilder();
//		Arrays.sort(arr);
//		String first = arr[0];
//		String last = arr[arr.length-1];
//		char[] firstletter = first.toCharArray();
//		char[] lastletter = last.toCharArray();
//		for (int i = 0; i < firstletter.length; i++) 
//		{
//			if (firstletter[i]!=lastletter[i] )
//			{
//				break;
//			}
//			result.append(firstletter[i]);
//			
//		}
//		String finalString = new String(result);
//		System.out.println(finalString);
//		return finalString;
//	    
//	    
//		
//	}
	
	
	public static void Q7() 
	{
		String arr[] = {"flower", "flow", "flight"};
		StringBuilder result = new StringBuilder();
//		Shot the Arrays
		Arrays.sort(arr);
		String first = arr[0];
		String last = arr[arr.length-1];
		
		char[] firstarr= first.toCharArray();
		char[] lastarr= last.toCharArray();
		for(int i = 0; i<firstarr.length; i++)
		{
			if(firstarr[i]==lastarr[i])
			{
				result.append(firstarr[i]);
			}
			else
			{
                break;
            }
		}
		System.out.println(result);
		
		
	}
	public static void q8(String romanString) 
	{
		int total = 0;
		int prev = 0;
		for (int i =romanString.length()-1 ; i >=0 ; i--) 
		{
			
			char ch = romanString.charAt(i);
			int curr = value(ch);
			if (curr<prev) 
			{
				total-=curr;
				
			} else {
				total+=curr;
			}
			prev=curr;
		}
		System.out.println(total);
		
	}
	public static int value(char ch) 
	{
		switch (ch) 
		{
		
		case 'I':
			
			return 1;
		case 'V':
			
			return 5;
		case 'X':
			
			return 10;
		case 'L':
	
			return 50;
		case 'C':
	
			return 100;
		case 'D':
	
			return 500;
		case 'M':
	
			return 1000;

		default:
			return 0;
		}
		
	}
		public static boolean isValidString(String str)
		{
			String prevString;
			do
			{
				prevString=str;
				str= str.replace("()", "");
				str= str.replace("{}", "");
				str= str.replace("[]", "");
			}
			while(!str.equals(prevString));
			return str.isEmpty();			
		}

	public static void q10()
	{
		String heysStack="sadbutsad";
		String needle="sad";
		System.out.println(heysStack.indexOf(needle));
	}
	public static void q11() 
	{
		String str="Hello World";
		String arr[]=str.trim().split("\\s1");
		String lastword =arr[arr.length-1];
		System.out.println(lastword.length());
	
		
	}
	public static String Q12(String a, String b) 
	{
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0) 
        {
            int sum = carry;

            if (i >= 0) 
            {
            	 sum += a.charAt(i) - '0';
                 i--;
             }

             if (j >= 0) 
             {
                 sum += b.charAt(j) - '0';
                 j--;
             }

             result.append(sum % 2);
             carry = sum / 2;       
         }

         if (carry != 0) 
         { 
        	 result.append(carry);
         }

         return result.reverse().toString(); 
     }
	public static boolean q13() 
	{
		String str="A man, a plan, a canal: Panama";
		int left=0;
		int right=str.length()-1;
		while (left<right)
		{
			//skip non-alphanumeric left to right
			while(left<right &&! Character.isLetterOrDigit(str.charAt(left)))
			{
				//System.out.println("check");
				left++;
			}
			//skip non-alphanumeric right to left
			while (left<right && !Character.isLetterOrDigit(str.charAt(right)))
			{
				//System.out.println("check");
				right--;
			}
			
			//comapre
			if(Character.toLowerCase(str.charAt(left))!=Character.toLowerCase(str.charAt(right)))
			{
				return false;
			}
			left++;
			right--;
			
			
		}
		return true;
		
	}
	public static boolean q14()
	{
		System.out.println("Q14");
		String str="abcde";
		String goal="cdeab";
		String s3 =str.concat(str);
		if(s3.contains(goal))
		{
			return true;
		}
		else
		{
			return false;
		}
		
	}
	
	
	public static int q15(String str) 
	{
		System.out.println("Q15");
		String arr[] = str.split("-");
		int daycount = 0;
		int year = Integer.parseInt(arr[0]);
		int month = Integer.parseInt(arr[1]);
		int date = Integer.parseInt(arr[2]);
		int daysinmont [] = {31,28,31,30,31,30,31,31,30,31,30,31};
		if (isleapyear(year)) 
		{
			
			daysinmont[1]=29;
		}
		for (int i = 0; i < month-1; i++) 
		{
			
			daycount+=daysinmont[i];
		}
		daycount+=date;
		return daycount;
		
	}
	public static boolean isleapyear(int year) 
	{
		return (year%4==0 && year%100!=0)||(year%100==0);
		
	}
	public static void main(String[] args)
	{
		System.out.println("Q1");
		q1();
		System.out.println("Q2");
		q2();
		System.out.println("Q3");
		q3();
		System.out.println("Q4");
		q4();
		System.out.println("Q5");
		q5();
		System.out.println("Q6");
		q6();
		System.out.println("Q7");
         String arr[] = { "flower", "flow", "flight"};
		Q7();
		String romanString = "XIV";
	    System.out.println("Q8");
		q8(romanString);
		System.out.println("Q9");
		String str= "()[]{}" ;
		System.out.println(isValidString(str));
		System.out.println("Q10");
		q10();
		System.out.println("Q11");
		q11();
		System.out.println("Q13");
		System.out.println(q13());
		
		System.out.println(q14());
		String str1="2019-01-09";
		System.out.println(q15(str1));
		
		
		
	}
}
