/*
1       2       4       7       11
        3       5       8       12
                6       9       13
                        10      14
                                15
                                */

public class Example01{
	public static void main(String[] args) {
		int N=5;
		int cnt=1;
		for(int i=1;i<=N;i++){
			 int c=cnt;
			 for(int sp=1;sp<i;sp++)
			 	System.out.print("\t");

			 for(int j=i;j<=N;j++){
			 	 System.out.print(c+"\t");
			 	 c=c+j;
			 }

			 cnt=cnt+i+1;
			 System.out.println();
		}
	}
}