/*
1
2       6
3       7       10
4       8       11      13
5       9       12      14      15
*/
public class Example04  {

	public static void main(String[] args) {
			int N=5;
			int cnt=1;

			for(int i=N;i>=1;i--){
					int c=cnt;
				 for(int j=N;j>=i;j--){
				 		System.out.print(c+"\t");
				 		c=c+j-1;
				 }	
				 System.out.println();
				 cnt++;
			}


	}
	
}