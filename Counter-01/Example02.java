public  class Example01  {
	public static void main(String[] args) {	
		int N=5;
		for(int i=1;i<=N;i++){
				int c=(i * (i+1))/2;
			for(int j=i;j>=1;j--){
				System.out.print(c + "\t");
				c--;
			}
			System.out.println();
		}
	}
	
}