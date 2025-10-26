package constructor;

public class Test1 {
	
	int rollnum;
	String name;
	char grad;
	
	Test1(int id,String sname, char sgrad){
		
		rollnum=id;
		name=sname;
		grad=sgrad;
	
	}
 void printStudentData() {
		 
		 System.out.println(rollnum+" "+name+" "+grad); 
	 }
}
