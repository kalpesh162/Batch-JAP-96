/*
Ea      Db      Cd      Bg      Ak
Ic      He      Gh      Fl
Lf      Ki      Jm
Nj      Mn
Oo

*/

public class Example01 {

	public static void main(String[] args) {
			int N=5;
			int cnt1=N; int cnt2=1;
			for(int i1=N,i2=1;i1>=1 ;i1--,i2++){
					int c1=cnt1; int c2=cnt2;
				for(int j1=1,j2=i2;j1<=i1;j1++,j2++){
					System.out.print((char)(c1+64));
					System.out.print((char)(c2+96)+"\t");
					c1--;
					c2=c2+j2;

				}
				System.out.println();
				cnt1=cnt1+i1-1;
				cnt2=cnt2+(i2+1);
			}



	}
	
}