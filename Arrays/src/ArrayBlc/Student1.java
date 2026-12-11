package ArrayBlc;

public class Student1 {

	private int id;
	private String name;
	private double marks;
	
	public Student1(int id,String name,double marks)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMarks() {
		return 0.0;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
	
}
