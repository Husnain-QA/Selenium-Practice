import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		// For Loop with if / else conditions
		
		
		int[] arr2 = {2,3,4,22,12,15,18,37,23,20};
		
		for (int i = 0 ; i < arr2.length ; i++)
		{
			if (arr2[i] % 2 == 0)
			{
				System.out.println(arr2[i] + "is multiple");
			}
			else {
				System.out.println(arr2[i] + "is not multiple");
			}
		}
		
		
		
		String[] name = {"hanan" ,"husnain" ,"moeed" ,"Ali"};
		
		for (int n = 0 ; n < name.length ; n++)       //  0 < 4
		{
			if (name[n] == "husnain" || name[n] == "Ali")
			{
			   System.out.println(name[n] + " - is a good match");
			}
			
			else {
				System.out.println(name[n] + " - is not a good match");	
			}
		}
		
		System.out.println("------------------------------");
		
		
		
		// Use ArrayList
		
		
		
		 System.out.println("**ArrayList**");
	
		// object "new" is used for methods in class
		 
		ArrayList<String> b = new ArrayList<String>();
		
		b.add("husnain");
		b.add("asad");
		b.add("zeeshan");
		b.add("moeed");
		b.add("hammad");
		
		System.out.println(b.get(2));
		
		
		for (int y = 0; y < b.size(); y++)
		{
			System.out.println(b.get(y));
		}
		
		System.out.println("------------------------------");
		
		for ( String val : b)
		{
			System.out.println(val);
		}
		
		
		System.out.println("------------------------------");
		
		
		
		for (int p = 0; p < b.size(); p++)
		{
			if ( b.get(p) == "moeed" )
				{
						System.out.println( b.get(p) + "is Correct");
				}
			else {
				System.out.println( b.get(p));
			}
		}
		       
		
		
		
		System.out.println("------------------------------");
		
		
		// to check item is present in ArrayList
		
		System.out.println(b.contains("zeeshan"));
		
		
		
		
		
		
		
		// Use ArrayList in Simple Array
		
		
		
		
		String[] ttnm = {"mazhar" ,"zaid" ,"zunair" ,"shahzaib"};
		
		
		List<String> nameArrayList = Arrays.asList(name);
		nameArrayList.contains("husnain");
		
		
	}

}
