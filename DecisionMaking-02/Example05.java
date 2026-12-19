public class Example05 {
	public static void main(String[] args) {
		int N=5;	
		for(int i=1;i<2*N;i++){
			if(i<=N){
				for(int j=1;j<=i;j++)
			 	   System.out.print("\u2764");
			}
			else{  // i=6   i=7  i=8 i=9
				for(int j=i;j<2*N;j++)
					System.out.print("\u2764");
			}
			 System.out.println();
		}

	}
	
}