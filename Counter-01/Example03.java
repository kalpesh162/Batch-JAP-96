public class Example03  {

	public static void main(String[] args) {
			int N=5;
			int cnt=N*(N+1)/2;

			for(int i=1;i<=N;i++){
					int c=cnt;
				 for(int j=1;j<=i;j++){
				 		System.out.print(c+"\t");
				 		c++;
				 }	
				 System.out.println();
				 cnt=cnt-i-1;
			}


	}
	
}