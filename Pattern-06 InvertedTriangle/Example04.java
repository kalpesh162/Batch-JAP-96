/*
54321
 4321
  321
   21
    1
*/
class Example04 {
	public static void main(String[] args) {
       int N=5;

       for(int i=N;i>=1;i--){

       	    for(int sp=i;sp<N ;sp++){
                System.out.print(" ");
            }

       		for(int j=i;j>=1;j--){
       			  System.out.print(j);
       		}
       		System.out.println();
       }
		
	}	
}