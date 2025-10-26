package LogicalPrograms;

public class Removingowels {

	public static void main(String[] args) {
		String m="kashir"; // mmb
		String m1="";
		
		for(int i=0;i<=m.length()-1;i++) {
			
		char	temp =m.charAt(i);
		if(temp=='k' || temp=='s' || temp== 'h' || temp == 'r') {
			 continue;
			
		}
		m1=m1+temp;
		}
		System.out.println(m1);
	}

}
