class Atm{
	public static void main(String[] args) {
		
		double balance=1000;
		int amt=100;
		int noOfTransaction=0;

		while(balance>=amt){
			balance=balance-amt;
			amt=amt+50;  //amt+=50;
			noOfTransaction++;
		}

		System.out.println(noOfTransaction);

	}
}