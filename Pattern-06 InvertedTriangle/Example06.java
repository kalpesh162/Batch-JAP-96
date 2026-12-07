/*
12345
 2345
  345
   45
    5
*/
class Example06 {
	public static void main(String[] args) {
       int N=5;

       for(int i=1;i<=N;i++){

       	    for(int sp=1;sp<i ;sp++){
                System.out.print(" ");
            }

       		for(int j=i;j<=N;j++){
       			  System.out.print(j);
       		}
       		System.out.println();
       }
		
	}	
}