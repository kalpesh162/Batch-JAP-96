class Shopping{

	public static void main(String[] args) {
			
			double money=2000;
			int price=200;
			int noOfItems=0;
			/*
			while(money>=price){

				money=money-price;
				price=price+100;
				noOfItems++;

			}
		
			System.out.println(noOfItems);
			*/
			for(price=200; money>=price ;price=price+100){
				money=money-price;
				noOfItems++;
			}

			System.out.println(noOfItems);


	}
}