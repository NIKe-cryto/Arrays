package ArraysElc;

public class Sum_Min_Max {
	public static void main(String args[])
	{
		int size=Integer.parseInt(IO.readln("Enter size of an Array: "));
		
		int arr[]=new int[size];
		for(int i=0; i<arr.length;i++)
		{
			arr[i]=Integer.parseInt(IO.readln("Enter Value: "));
			
		}
		
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int i=0; i<arr.length; i++)
		{
			if(max<arr[i])
			{
				max=arr[i];
			}
		}
		for(int i=0; i<arr.length; i++)
		{
			if(min>arr[i])
			{
				min=arr[i];
			}
		}
		int sum=min+max;
		IO.println("Sum Of Min & Max Value is:"+sum);
	}

}
