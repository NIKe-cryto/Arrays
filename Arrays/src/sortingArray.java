import java.util.Arrays;

public class sortingArray {
	public static void main(String args[])
	{
		int size=Integer.parseInt(IO.readln("Enter Size: "));
		int arr[]=new int[size];
		boolean isSorted=true;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=Integer.parseInt(IO.readln("Enter value: "));
			
	
		}
		 for (int i = 0; i < arr.length - 1; i++) {

	            if (arr[i] > arr[i + 1]) {
	                isSorted = false;
	                break;
	            }
	        }

		if(isSorted)
		{
			IO.print("Array is sorted: ");
		}
		else
		{
			
			IO.println("Array not sorted");
		}




	}

}
