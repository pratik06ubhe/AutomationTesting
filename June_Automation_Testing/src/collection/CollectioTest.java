package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CollectioTest {

	public static void main(String[] args) {
//
//		 ArrayList<String> mylist1= new ArrayList();
//		 
//		List list1= new ArrayList();
//		
		ArrayList mylist = new ArrayList();
		
		// int a[]={1,2,3,4,5,6};// a.length
		 
		
	System.out.println(	mylist.isEmpty());
	
		System.out.println("=============Adding data===============");
		mylist.add(100.12); //0
		mylist.add("Automation");//1
		mylist.add('A');//2
		mylist.add(1.2255); //3
		mylist.add(true);//4
		mylist.add(100);//5
		mylist.add(null);	
		mylist.add(null);
		mylist.add(null);
		mylist.add(null);
		mylist.add(null);
		System.out.println("=============After Adding data===============");
		System.out.println(	mylist.isEmpty());
		
		System.out.println("Size of list is : "+mylist.size());	
	    System.out.println("Oringnal List "+mylist);
	    mylist.remove(1);
	    System.out.println("After removing:" + mylist );
		mylist.add(1,"Pune");
		System.out.println("After adding : "+mylist);
		System.out.println(mylist.get(2));
		
		System.out.println("=============Using for loop===============");
		for(int i=0;i<mylist.size(); i++) {
			
			System.out.println("Using loop "+mylist.get(i));
			
		}
		System.out.println("=============using for each loop===============");
		
		for(Object i:mylist) {
			System.out.println(i);
		}
		
		System.out.println("=============Iterator===============");
		// iterator
		
		 Iterator it = mylist.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		ArrayList mylist2 = new ArrayList();
		mylist2.add("Pune");
		mylist2.add('A');
		
		mylist.removeAll(mylist2);
		System.out.println(mylist2);
		mylist.clear();
		System.out.println(mylist.isEmpty());
		
	} 

}
