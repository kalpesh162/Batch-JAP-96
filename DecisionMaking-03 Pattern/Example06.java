/*
11111
 2222
  333
   44
    5
   44
  333
 2222
11111

*/
public class Example06 {

	public static void main(String[] args) {
			int N=5;

			for(int i=1;i<2*N;i++){
					if(i<=N){
						//space Loop
						for(int sp=1;sp<i;sp++)
							System.out.print(" ");

						// Star Pattern
						for(int j=1;j<=N-i+1;j++)
							System.out.print(i);

					}
					else{
						// space loop
						for(int sp=i;sp<2*N-1;sp++)
							System.out.print(" ");

						// start loop
						for(int j=1;j<=(i-N+1);j++)
							System.out.print(2*N-i);

					}

					System.out.println();

			}

	}
	
}