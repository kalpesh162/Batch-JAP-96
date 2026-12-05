/*
    5
   44
  333
 2222
11111
*/

public class Example02  {

	public static void main(String[] args) {
		
		int N=5;

		for(int i=N;i>=1;i--){

			// space Loop
			for(int sp=1;sp<i;sp++)
				System.out.print(" ");

			 for(int j=i;j<=N;j++){
			 	System.out.print(i);
			 }
			 System.out.println();
		}


	}
	
}