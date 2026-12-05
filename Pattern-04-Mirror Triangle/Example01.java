/*
    1
   22
  333
 4444
55555
*/

public class Example01  {

	public static void main(String[] args) {
		
		int N=5;

		for(int i=1;i<=N;i++){

			// space Loop
			for(int sp=i;sp<5;sp++)
				System.out.print(" ");

			// 1 22 333 4444 55555
			 for(int j=1;j<=i;j++){
			 	System.out.print(i);
			 }
			 System.out.println();
		}


	}
	
}