package ArraysElc;

public record Student(String name,EducationInsititue educational) {
	
	public void viewCourseAndFees()
	{
       Course[] courses = educational.courses();
       
       for(Course cour:courses)
       {
    	      IO.println(cour);
       }
       
	}
	
	public void viewoffers(){
		Offer[] offers = educational.offers();

		 for(Offer offer:offers)
	       {
	    	      IO.println(offer);
	       }
	}

}
