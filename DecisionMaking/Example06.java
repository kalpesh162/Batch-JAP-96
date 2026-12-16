/*
11110
11101
11011
10111
01111
*/
public class Example06  {

	public static void main(String[] args) {
		int N=5;

		for(int i=1;i<=N;i++){
			 for(int j=1;j<=N;j++){
                  if((i+j)==N+1)
                  	System.out.print("0");
                  else
                  	System.out.print("1");

			 }

			 System.out.println();
		}
	}
	
}