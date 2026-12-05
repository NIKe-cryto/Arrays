package ArraysElc;

public class SumOf_last_firstvalue {

	public static void main(String args[])
	{
		int arr[]= {1,2,3,4,5,6};
		
		int sum=arr[0]+arr[arr.length-1];
		IO.println("Sum of Last And First Digit: "+sum);
	}
}
