package ArraysElc;
import ArrayBlc.Student1;
public class StudentArrayDemo {

	public static void main(String[] args) {
   
		Student1 []s=new Student1[3];
		s[0]=new Student1(101,"Ravi",89.5);
		s[1]=new Student1(102,"Anita",92.0);
		s[2]=new Student1(103,"Kiran",85.75);
		for(Student1 s1:s)
		{
			IO.println(s1);
		}

	}
	

}
