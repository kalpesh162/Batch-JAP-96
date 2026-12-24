/*
5
54
543
5432
54321
5432
543
54
5
*/
public class Example03 {

	public static void main(String[] args) {
		int N=5;
		for(int i=1;i<2*N;i++){
			 if(i<=N){

			 	for(int j=N;j>=(N-i+1);j--)
			 		System.out.print(j);
			 }
			 else{  // i=6  N=5  2*N
			 	
			   for(int j=N;j>=(i-N+1);j--)
			     	System.out.print(j);
			 }

			 System.out.println();
		}
	}
	
}