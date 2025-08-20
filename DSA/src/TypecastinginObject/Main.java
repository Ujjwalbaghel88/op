package TypecastinginObject;

public class Main
{

	public static void main(String[] args) 
	{Object o = new String("pranay");

	// Using instanceof
	if (o instanceof String) {
	    String s = (String) o;
	    System.out.println("Casted using instanceof: " + s);
	}

	// Using getClass()
	if (o.getClass() == String.class) {
	    String s2 = (String) o;
	    System.out.println("Casted using getClass: " + s2);
	}

		

	}

}
