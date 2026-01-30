package Work_with_recursion;

public class Generate10to1 {


	
public static void printNum(int n) {
		
		//Below condition is base condition
		if(n==0) {
			return;
		}
		
		System.out.println(n);
		printNum(n-1);
	}
	
	public static void main(String[] args) {
		int n=10;
		printNum(n);

	}

}
