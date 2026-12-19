/*
54321
44321
33321
22221
11111
*/
public class Example02  {
	public static void main(String[] args) {
		int N=5;
		for(int i=N;i>=1;i--){

			 for(int j=i;j<=N;j++){
			 	 System.out.print(i);
			 }
			 for(int j=i;j>1;j--){
			 	System.out.print(j-1);
			 }
			 System.out.println();
		}
	}
}