import java.util.Scanner;

public class TAX {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    long[] money =new long[] {0, 5_000_000, 10_000_000, 18_000_000, 32_000_000, 52_000_000, 80_000_000, Long.MAX_VALUE};
    double[] rate= new double[] {0.05, 0.1, 0.15, 0.2, 0.25, 0.3, 0.35};
    long M = sc.nextLong()-9_000_000;
    double tax=0;

    for(var i=0; i<money.length; i++) {
        if(M>=money[i]) {
            tax+=(Math.min(money[i+1], M)-money[i])*rate[i];
        }
    }
    System.out.println(Math.round(tax));
}
}
