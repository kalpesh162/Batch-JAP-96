public class Example03 {

	public static void main(String[] args) {
		int N=5;
		// Upper Triangle
		for(int i=1;i<=N;i++){
			 for(int j=1;j<=i;j++)
			 	System.out.print("*");
			 System.out.println();
		}

		// Lower Triangle

		for(int i=N-1;i>=1;i--){
			for(int j=1;j<=i;j++){
				System.out.print("*");
			}
			System.out.println();
		}


	}
	
}