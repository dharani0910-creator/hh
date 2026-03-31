package wj5a6601;




	public class bank_compound extends bankbalance{
		int principleamount;
		int time;
		int rateofintrest;
		public void compound()
		{
			System.out.println("compound intrest"+(principleamount*time*rateofintrest)/100);
			
		}
		public static void main(String[] args) 
		{
			bank_compound b=new bank_compound();
			b.deposit(10000000);
			b.withdraw(100);
			b.principleamount=1000000;
			b.time=2;
			b.rateofintrest=5;
			b.compound();
			
		}

}
