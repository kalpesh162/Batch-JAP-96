/*
1
3       2
6       5       4
10      9       8       7
15      14      13      12      11
*/
public  class Example01  {
	public static void main(String[] args) {
		
		int N=5;
		int cnt=1;
		for(int i=1;i<=N;i++){

			int c=cnt;
			for(int j=i;j>=1;j--){
				System.out.print(c+"\t");
				c--;
			}

			System.out.println();
			cnt=cnt+i+1;

		}
	}
	
}