package oops;

public class StudentInfo2 {

	public static void main(String[] args) {
	
		StudentInfo stu = new StudentInfo();
		 stu.rollNum= 21;
		 stu.name= "Aarti";
		 stu.grad= 'A';
		 stu.printStudentData();
		
		 stu.student0();
		 stu.student1();
		 
		stu.student3(21, "Aarti", 'A');
		stu.student4("ABC");
	}

}
