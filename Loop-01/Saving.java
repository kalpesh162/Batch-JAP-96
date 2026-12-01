class Saving{

	public static void main(String[] args) {
			
			double saving=0;
			double money=10;
			int day=0;

			while(saving<1000){
				  day++;
				  saving=saving+money;
				  money=money+10;
			}

			System.out.println(day +"  "+saving);

	}
}