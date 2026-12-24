/*
555555555
4444 4444
333   333
22     22
1       1
*/

public class Example01  {

	public static void main(String[] args) {
		
		int N=5;

		for(int i=N;i>=1;i--){
			  if(i==N){
			  	 for(int j=1;j<2*N;j++)
			  	 	System.out.print(i);
			  }
			  else{
			  		for(int j=1;j<=i;j++)
			  			System.out.print(i);
			  		for(int sp=1;sp<=2*(N-i+1)-3;sp++)
			  			System.out.print(" ");

			  		for(int j=1;j<=i;j++)
			  			System.out.print(i);

			  }
			  System.out.println();
		}

	}
	
}