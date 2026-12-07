package ArraysElc;

public class MerraginArray {

	public static void main(String[] args) {

int size1=Integer.parseInt(IO.readln("Enter Size: "));
  int arr1[]=new int[size1];
  for(int i=0;i<arr1.length;i++)
  {
	  arr1[i]=Integer.parseInt(IO.readln("Enter Value: "));
	  
  }
  IO.println("Array 1: ");
  int size2=Integer.parseInt(IO.readln("Enter Size: "));
  int arr2[]=new int[size2];
  for(int i=0;i<arr2.length;i++)
  {
	  arr2[i]=Integer.parseInt(IO.readln("Enter Value: "));
	  
  }
  IO.println("Array 2: ");
  int newArray[]=merrgingTwoArray(arr1,arr2); 
  IO.println("Mergeed Array is: ");
  for (int i = 0; i < newArray.length; i++) {
      IO.print(newArray[i] + " ");
  }
	}
	
	public static int[] merrgingTwoArray(int arr1[],int arr2[])
	{
		int newArray[]=new int[arr1.length+arr2.length];
		
		for(int i=0;i<arr1.length;i++)
		{
			newArray[i]=arr1[i];
		}

		for(int i=0;i<arr2.length;i++)
		{
			   newArray[arr1.length + i] = arr2[i];
		}
		
		return newArray;
	}

}
