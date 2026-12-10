package ArraysElc;

import ArrayBlc.Customer;

import java.util.Arrays;
import java.util.Comparator;
public class CustomerComparator {

	//private static final String Comparator = null;

	public static void main(String[] args) {

Customer cust[]= new Customer[3];
      cust[0]= new Customer(116,"Raj",5049.3);
      cust[1]= new Customer(112,"Umesh",9049.3);    
      cust[2]= new Customer(100,"Ravi",2049.3);	
      IO.println("Original Order: ");
      IO.println();
	for(Customer c:cust)
	{
		IO.println(c);
	}
	IO.println();
	IO.println(" Sorting Order based on Bill: ");
	IO.println();
	
Comparator<Customer>cmp=(c1,c2)->Double.compare(c1.bill(), c2.bill());
Arrays.sort(cust,cmp);

for(Customer c:cust)
{
	IO.println(c);
}
IO.println();
IO.println(" Sorting Order based on Name: ");
IO.println();
Comparator<Customer>cmp1=(c1,c2)->c1.name().compareTo(c2.name());
Arrays.sort(cust,cmp);
for(Customer c1:cust)
{
	IO.println(c1);
}
IO.println();
IO.println(" Sorting Order based on Id: ");
IO.println();

Comparator<Customer>cmp2=(c1,c2)->Integer.compare(c1.id(),c2.id());
Arrays.sort(cust,cmp);
for(Customer c1:cust)
{
	IO.println(c1);
}

}
}