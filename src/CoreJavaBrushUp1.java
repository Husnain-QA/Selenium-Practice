
public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a = 5;
		char c = 'n';
		double d = 4.33;
		boolean e = false;
		
		
		
		System.out.println(a + "is the best number");
		
		
		int[] arr = {3,17,21,12,4,6};
		
		
		System.out.println(arr[2]);		
		System.out.println("is the best");	
		
		
		System.out.println("------For loop with int------"); 
		
		
		int[] arr1 = {12,4,6,32,11,9,7};           //length = 7
		
		for (int i = 0 ; i < arr1.length ; i++)
		{
			
			System.out.println(arr1[i]);     
			
		}
		
		System.out.println("------For loop with string------"); 
		
		
		
		String[] name = {"husnain","fahad","hamza"};
		
		for (int n = 0 ; n < name.length ; n++)
		{
			
			System.out.println(name[n]);
			
		}
		
		System.out.println("------For loop by enhanced------"); 
		
		for(String s: name)
		{
			System.out.println(s);
		}
		
		
		
		int[] zks = {22,21,33,76,43,90};
		
		
		for(int r : zks)
		{
			System.out.println(r);
		}
		
		
		
		
		
		
		
		
		
		
		
	}

}
