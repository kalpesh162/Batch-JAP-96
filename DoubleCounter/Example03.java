/*
AO      FM      JJ      MF      OA
        BN      GK      KG      NB
                CL      HH      LC
                        DI      ID
                                EE
*/

public class Example03  {

	public static void main(String[] args) {
			int N=5;
			int cnt1=1;
			int cnt2=(N*(N+1))/2;

			for(int i=1;i<=N;i++){
				int c1=cnt1;  int c2=cnt2;

				// space
				for(int sp=1;sp<i;sp++)
					System.out.print("\t");

				for(int j1=N,j2=i ; j1>=i ;j1--,j2++){
						System.out.print((char)(c1+64));
						System.out.print((char)(c2+64)+"\t");
						c1=c1+j1;
						c2=c2-j2-1;
				}
				System.out.println();
				cnt1++;
				cnt2=cnt2-i;

			}


	}
	
}