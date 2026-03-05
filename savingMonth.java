import java.util.Scanner;

public class savingMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		long target = sc.nextLong();
		int months = sc.nextInt();
		double deposite = 0;
		double step = 100000;
		while (step>=0.00001) {
			for (; ;deposite+=step) {
				if (CalTotalMoney(deposite, months)>target) {
					deposite-=step;
					step/=10;
					break;
				}
			}
		}
		System.out.printf("%.4f", deposite);
	}
	public static double CalTotalMoney (double deposite, int months) {
		double totalMoney = 0;
		for (int i=months; i>0; i--) {
			totalMoney+=MaxAmount(deposite, i);
		}
		return totalMoney;
	}
		
	
	public static double MaxAmount (double deposite, int month) {
		double [] rates = {0.039, 0.0392, 0.0395, 0.0399, 0.0404, 0.0554, 0.0572, 0.0592, 0.0614, 0.0638, 0.0664, 0.0692 };
		double maxAmount =0;
		if (month <= 12 ) {
			maxAmount = deposite*(rates[month-1]/12*month)+deposite;
		} else {
			int loop = month/12;
			int rest = month%12;
			double temp = deposite*Math.pow(1+rates[11], loop);
			if (rest!=0) {
				maxAmount = temp*(rates[rest-1]/12*rest)+temp;
			} else {
				maxAmount = temp;
			}
		}
		return maxAmount;
}
}
