package h1;

public class H1_main {
	public static void main(String[] args) {
		Zahl zahl = new Zahl();
		zahl.setEven();
		zahl.setPositive();
		zahl.setSmall();
		
		System.out.print("   even: "+ zahl.even);
		System.out.print("   positive: "+ zahl.positive);
		System.out.print("   small: "+ zahl.small);
				
		
		
	}
}