package ArraysElc;

public class Searching_Element {

	public static void main(String[] args) {

      int size=Integer.parseInt(IO.readln("Enter Size: "));
      
      int arr[]=new int [size];
      
      
      for (int i = 0; i < arr.length; i++) {
		arr[i]=Integer.parseInt(IO.readln("Enter Value: "));
	}
      
      int element=Integer.parseInt(IO.readln("Enter search Element: "));
      
      boolean isFound=false;
      
      for(int i=1; i<arr.length;i++)
      {
    	  if(arr[i]==element)
    	  {
    		  IO.println(element+" Element Found at index: "+i);
    		  isFound=true;
    		  break;
    	  }
    	  
    	 
      }
      if(!isFound)
      {
    	  IO.println("Element not Present in array");
      }

	}

}
