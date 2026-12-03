 class DayApp01  {
		
		public static void main(String[] args) {
				
				int week=1;
				for(int day=1;day<=31;){
						for(int cnt=1;cnt<=7 && day<=31;cnt++,day++){
							System.out.println(week +"  "+cnt);
						}
						week++;
				}

			
			}	
}