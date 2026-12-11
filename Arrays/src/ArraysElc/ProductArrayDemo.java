package ArraysElc;

import ArrayBlc.Product1;

public class ProductArrayDemo {

	public static void main(String[] args) {

      int size=Integer.parseInt(IO.readln("Enter Size: "));
 
      Product1 p[]=new Product1[size];
      for(int i=0; i<p.length;i++)
      {
    	  IO.println("Enter details for Product"+(i+ 1)+":");
    	  int id=Integer.parseInt(IO.readln("Enter id: "));
    	  String name=IO.readln("Enter Name:");
    	  double price=Double.parseDouble(IO.readln("Enter Pricee:"));
    	  p[i]=new Product1(id,name,price);
    	
      }
      int Search=Integer.parseInt(IO.readln("Enter Product Id to Search"));
      boolean flag=false;
      for(Product1 pro:p)
      {
    	  
    	  if(pro.getId()==Search)
    	  {
        	  IO.println("product found: "+pro);
        	  flag=true;
        	  break;
    	  }
      }
    	  
          if(!flag) {
        	  IO.println("Product with ID "+Search+" not found.");
          }
      
      
	

}
}
