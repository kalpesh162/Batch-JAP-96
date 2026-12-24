/*
555555555
4444 4444
333   333
22     22
1       1
*/

public class Example02  {

	public static void main(String[] args) {
		
		int N=5;

		for(int i=1;i<=N;i++){
			  if(i==1){
			  	 for(int j=1;j<2*N;j++)
			  	 	System.out.print(N-i+1);
			  }
			  else{
			  		for(int j=i;j<=N;j++)
			  			System.out.print(N-i+1);
			  		for(int sp=1;sp<=2*(i)-3;sp++)
			  			System.out.print(" ");

			  		for(int j=i;j<=N;j++)
			  			System.out.print(N-i+1);

			  }
			  System.out.println();
		}

	}
	
}