package ArraysElc;

public class Reverse_Array {

	public static void main(String args[])
	{
		int size=Integer.parseInt(IO.readln("Enter Size:"));
       
		int arr[]=new int[size];
		
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=Integer.parseInt(IO.readln("Enter Value: "));
			
			
		}
	
		
	
			
		for(int i=arr.length-1; i>=0; i--)
		{
			IO.println(i+" Reverse Order of Array: "+ arr[i]);
		}
		
		
	}
	
	
	
}
