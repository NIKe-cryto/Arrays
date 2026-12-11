package ArraysElc;

import ArrayBlc.Employee;

public class EmployeeArrayDemo {

	public static void main(String[] args) {

		int size=Integer.parseInt(IO.readln("Enter Size: "));
		Employee []emp=new Employee[size];
		for(int i=0;i<emp.length;i++) 
		{
              IO.println("Enter details for Employee "+(i+1)+":");
             
             int id=Integer.parseInt(IO.readln("Enter id: "));
             String name=IO.readln("Enter name: ");
             double salary=Double.parseDouble(IO.readln("Enter Salary"));
             IO.println();
             emp[i]=new Employee(id,name,salary);
             
	}
		for(Employee em:emp)
		{
			IO.println(em);
		}
	}



}
