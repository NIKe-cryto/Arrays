package ArraysElc;

public record EducationInsititue(Course[] courses, Offer[] offers) {

	public void enrollStudentInCourse(int courseid, String studentName) {
		try {

			if (courseid <= 0) {
				throw new IllegalArgumentException("Course Id canot Be empty");
			}

			for (Course course : courses) {
				if (course.courseid() == courseid) {
					IO.println(studentName + " has enrolled in " + course.coursename());
					break;
				}
			}
		} catch (IllegalArgumentException e) {
			e.getMessage();
		}

	}

}
