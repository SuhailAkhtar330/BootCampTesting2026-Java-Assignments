package CaseStudy;


//Assignment 3
//java program using constructor use variable fields
//-->webName
//-->webAge

public class WebsiteAssignment_03 {
	
	String webName;
	int webAge;
	
	//constructor
	WebsiteAssignment_03(String webName, int webAge) {
		this.webName = webName;
		this.webAge = webAge;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebsiteAssignment_03 obj1 = new WebsiteAssignment_03("Larry Page and Sergey Brin", 28);
		WebsiteAssignment_03 obj2 = new WebsiteAssignment_03("https://www.google.com/", 28);
		
		//accessing the data through reference
		System.out.println(obj1.webName+ " " +obj1.webAge);
		System.out.println(obj2.webName+ " " +obj2.webAge);
	}

}

