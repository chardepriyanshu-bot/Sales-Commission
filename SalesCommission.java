/*

*/
public class SalesCommission 
{
	
	public static void CommissionCalculator(long sales){
		
		double commission=0;
		String rate="";
		if (sales>=0 && sales<=20000)
		{
			rate= "5%";
			commission= 0.05*sales;
			
		}
		else if (sales>=20001 && sales<=50000)
		{
			rate= "12%";
			commission= 0.12*sales;
		}
		else{
			rate= "31%";
			commission= 0.31*sales;
		}
		
		System.out.println("The commission rate is "+ rate +" and commission amount is "+commission);
		
	}
	public static void main(String[] args) 
	{
		long monthlySales=2444;
		CommissionCalculator(monthlySales);
	}
}
