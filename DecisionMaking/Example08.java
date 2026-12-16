/*
11111
22222
33333
44444
55555

AAAAA
bbbbb
CCCCC
ddddd
EEEEE


*/
public class Example08  {

	public static void main(String[] args) {
		int N=5;

		for(int i=1;i<=N;i++){
			 for(int j=1;j<=N;j++){
                  if((i%2==1))
                  	System.out.print((char)(64+i));
                  else
                  	System.out.print((char)(96+i));

			 }

			 System.out.println();
		}
	}
	
}