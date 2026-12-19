/*
1
21
321
4321
54321
4321
321
21
1
*/
public class Example01 {

	public static void main(String[] args) {
		int N=5;
		for(int i=1;i<2*N;i++){
			 if(i<=N){
			 	for(int j=i;j>=1;j--)
			 		System.out.print(j);
			 }
			 else{  // i=6  N=5  2*N
			   for(int j=(2*N-i);j>=1;j--)
			     	System.out.print(j);
			 }

			 System.out.println();
		}
	}
	
}