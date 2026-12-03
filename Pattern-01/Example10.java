class Example10  {

	public static void main(String[] args) {
		
		int cnt=1;
		for(int i=1;i<=5;i++){
			 for(int j=1;j<=5;j++){
			 	//System.out.print(cnt++);
			 	//System.out.printf("%-4d",(64+cnt));
			 	System.out.printf("%-4c",(64+cnt));
			 	cnt++;
			 }
			 System.out.println();
		}

	}
	
}