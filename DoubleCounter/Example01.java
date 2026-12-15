/*
1       6       10      13      15
2       7       11      14
3       8       12
4       9
5
*/

public class Example01 {

	public static void main(String[] args) {
			int N=5;
			int cnt1=1;
			for(int i=1;i<=N;i++){
				int c1=cnt1;
			for(int j=N; j >= i ;j--){
				System.out.print(c1 +"\t");
				c1=c1+j;
			}
			cnt1++;
			System.out.println();
		}


	}
	
}