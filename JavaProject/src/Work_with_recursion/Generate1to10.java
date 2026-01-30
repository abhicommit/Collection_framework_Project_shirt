package Work_with_recursion;

public class Generate1to10 {

	
	
	public static void printNum(int n) {
		
		//Below condition is base condition
		if(n==11) {
			return;
		}
		
		System.out.println(n);
		printNum(n+1);
	}
	
	
	public static void main(String[] args) {
	
		int n=1;
		
		printNum(n);

	}

}
