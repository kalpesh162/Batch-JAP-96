 class DayApp  {
		
		public static void main(String[] args) {
				int day=1;
				int week=1;

				while(day<=31){
					int cnt=1;
					while(cnt<=7 && day<=31){
						System.out.println(week +"  "+cnt);
						cnt++;
						day++;
					}
					week++;
				}	


			}	
}