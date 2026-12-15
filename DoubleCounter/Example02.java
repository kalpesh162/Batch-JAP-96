/*
15      13      10      6       1
14      11      7       2
12      8       3
9       4
5
*/

public class Example02 {

	public static void main(String[] args) {
			int N=5;
			int cnt2=(N*(N+1))/2;
			for(int i=1;i<=N;i++){
					int c2=cnt2;
				for(int j=i; j <= N ;j++){
				System.out.print(c2 +"\t");
				c2=c2-j-1;
			}
			cnt2=cnt2-i;
			System.out.println();
		}


	}
	
}