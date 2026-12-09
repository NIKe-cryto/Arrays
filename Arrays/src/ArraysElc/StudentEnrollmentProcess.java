package ArraysElc;

import java.util.Scanner;

public class StudentEnrollmentProcess {

	public static void main(String[] args) {

		Course course[] = new Course[3];
		course[0] = new Course(1, "java", 35000.0);
		course[1] = new Course(2, ".Net", 32000.0);
		course[2] = new Course(3, "Phython", 32000.0);

		Offer offer[] = new Offer[1];
		offer[0] = new Offer("Special discount: Get 20% off on all courses!\r\n"
				+ "Limited time offer: Enroll in any two courses and get one course free!");

		EducationInsititue ei = new EducationInsititue(course, offer);
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Your name: ");
		String studentname = sc.nextLine();

		Student s = new Student(studentname, ei);
		s.viewCourseAndFees();
		s.viewoffers();
		
		IO.println("Enter course ID to enroll:");
		int courseId = sc.nextInt();
		ei.enrollStudentInCourse(courseId,studentname);
		
		sc.close();

	}

}
