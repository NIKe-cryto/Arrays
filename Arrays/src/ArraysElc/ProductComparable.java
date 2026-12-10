package ArraysElc;
import java.util.Arrays;

import ArrayBlc.Product;

public class ProductComparable {


	public static void main(String[] args) {

    int size=Integer.parseInt(IO.readln("Enter the size"));
		Product p[]=new Product[size];
		for(int i=0;i<size;i++)
		{
			int id=Integer.parseInt(IO.readln("Enter id: "));
			String name=IO.readln("Enter ProductName: ");
			double price=Double.parseDouble(IO.readln("Enter Price: "));
			p[i]=new Product(id,name,price);
		}
         
		Arrays.sort(p);
		
        for (Product product : p) {
            IO.println(product);
        }
        

      
	}

}
