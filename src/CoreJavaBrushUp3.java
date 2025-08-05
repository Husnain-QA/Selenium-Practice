
public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// Splited String
		
		
		
		String s = "My Name is Husnain";
		String[] splittedString = s.split("is");
		
		System.out.println(splittedString[0]);
		System.out.println(splittedString[1]);
	
		
		
		System.out.println(splittedString[1].trim());
		
		
		
		// Straight String
		
		for ( int i = 0; i < s.length(); i++)
		{
			System.out.println(s.charAt(i));
		}
		
		
		
		System.out.println("----------------------------");
		
		
		
		// Reverse String
		
		for ( int b = s.length()-1; b >= 0; b--)
		{
			System.out.println(s.charAt(b));
		}
		
		
		
	}

}
