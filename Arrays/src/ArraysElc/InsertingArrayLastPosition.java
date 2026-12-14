package ArraysElc;

public class InsertingArrayLastPosition {
	public static void main(String args[])
	{
		int arr[]= {10,20,30,40,50,60};
		int insertArray=70;
		IO.print("Original Arrays: ");
		for(int arrays:arr)
		{
			IO.print(arrays+" ");
		}
		int[] newArrays=new int[arr.length+1];
		
		for(int i=0;i<arr.length;i++)
		{
			newArrays[i]=arr[i];
		}
		
		 newArrays[arr.length] = insertArray;
		 IO.print("\nAfter Inserting New Value: ");
		 for(int ar:newArrays)
		 {
			 IO.print(ar+" ");
		 }
	}

}
