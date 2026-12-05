class Table  {

	public static void main(String[] args) {
		
		int num=10;
		for(int i=1;i<=10;i++)
			System.out.println(num*i);
		System.out.println("------------------");

		for(int i=1;i<=10;i++)
			System.out.printf("%4d\n",num*i);

System.out.println("------------------");
			for(int i=1;i<=10;i++)
			System.out.printf("%-4d\n",num*i);


	}
	
}