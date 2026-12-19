public class Example06  {

	public static void main(String[] args) {
		
		int N=5;

		for(int i=1;i<2*N;i++){
			  if(i<=N){
			  	for(int j=1;j<=i;j++)
			  		System.out.print(i);
			  }
			  else{
			  	for(int j=i;j<2*N;j++)
			  		System.out.print(2*N-i);
			  }

			  System.out.println();
		}

	}
	
}