/*
123454321
1234 4321
123   321
12     21
1       1
*/

public class Example03 {

	public static void main(String[] args) {
		
		int N=9;

		for(int i=1;i<=N;i++){
			  if(i==1){
			  	 for(int j=1;j<=N;j++)
			  	 	System.out.print(j);
			  	 for(int j=N-1;j>=1;j--)
			  	 	System.out.print(j);
			  	 
			  }
			  else{
			  		for(int j=1;j<=N-i+1;j++)
			  			System.out.print(j);
			  		for(int sp=1;sp<=2*(i)-3;sp++)
			  			System.out.print(" ");

			  		for(int j=N-i+1;j>=1;j--)
			  			System.out.print(j);
			  }
			  System.out.println();
		}

	}
	
}