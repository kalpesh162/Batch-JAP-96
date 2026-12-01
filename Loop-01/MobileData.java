class MobileData{
	public static void main(String[] args) {
	
		double data=10.0;
		double usageData=1;
		int day=0;
		/*
		while(data>usageData){
			 day++;
			 data=data-usageData;
			 usageData=usageData+0.5;	 
		}

		System.out.println(day);

		*/

		for(usageData=1; data>usageData;usageData=usageData+0.5){
			data=data-usageData;
			day++;
		}
		System.out.println(day);

	}
}