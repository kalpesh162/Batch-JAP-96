/*
11111
AAAAA  64+1
11111 
BBBBB  64+2   i=4 
11111
      64 +3    i=6

*/
public class Example09  {

	public static void main(String[] args) {
		int N=40;
   		
		for(int i=1;i<=N;i++){
			 for(int j=1;j<=N;j++){
                  if((i%2==0))
                  	System.out.print((char)(64+x/2));
                  else
                  	System.out.print("1");

			 }
			
			 System.out.println();
		}
	}
	
}