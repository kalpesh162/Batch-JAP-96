/*
                                EO
                        IJ      DN
                LF      HI      CM
        NC      KE      GH      BL
OA      MB      JD      FG      AK
*/

public class Example02{
	public static void main(String[] args) {
		int N=5;
		int cnt1=(N*(N+1))/2;
		int cnt2=N;

		for(int i1=N;i1>=1;i1--){
               for(int sp=1;sp<i1;sp++)
               	System.out.print("\t");

			int c1=cnt1; int c2=cnt2;

			 for(int j1=i1;j1<=N;j1++){
			 	 System.out.print((char)(c2+64));
			 	 System.out.print((char)(c1+64)+"\t");
			 	 c1=c1+j1;
			 	 c2=c2-(j1+1);
			 }
			 cnt1=cnt1-i1;
			 cnt2=cnt2+(i1-1);
			 System.out.println();
		}
	}
}