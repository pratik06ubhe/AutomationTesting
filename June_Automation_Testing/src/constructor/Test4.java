package constructor;

public class Test4 {

	//10.5,11.5,12.5

	public class Test5 {

	}


	double width, height, depth;
	
	Test4(){
		width=height=depth=0;
		
	}
	Test4(double w, double h, double l){
		width= w;
		height=h;
		depth=l;
		
	}
	
	
	Test4(int len){
		
		width=height=depth=len;
	}
	 double volume(){
		 
		 return (width*height*depth);
		
	 }

}
