import java.util.Scanner;

public class PURCHASE3 {
public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int p=sc.nextInt();
		int m=sc.nextInt();
		int n=sc.nextInt();
		double r=sc.nextDouble();
		double payment;
		
		int principle = p-m;
		double t1=Math.pow(1+r, n);
		payment=principle*r*(t1/(t1-1));
		System.out.println((long)payment);
	}
}
