/*
54321
 5432
  543
   54
    5
*/
class Example05 {
	public static void main(String[] args) {
       int N=5;

       for(int i=1;i<=N;i++){

       	    for(int sp=1;sp<i ;sp++){
                System.out.print(" ");
            }

       		for(int j=N;j>=i;j--){
       			  System.out.print(j);
       		}
       		System.out.println();
       }
		
	}	
}