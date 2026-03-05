import java.util.Scanner;

public class DISCOUNT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    double[] money= new double[] {0, 5_000_000, 20_000_000, 100_000_000, 300_000_000, 600_000_000, 900_000_000,Long.MAX_VALUE};
    double[] rate= new double[] {1, 0.97, 0.95, 0.93, 0.9, 0.88, 0.85};
    double M=sc.nextDouble();
    double discount=0;

    for(var i=0; i<money.length-1;i++) {
        if(M>=money[i]) {
            discount+=(Math.min(money[i+1], M)-money[i])*rate[i];
        }
    }
    for( var i=0; i<3; i++) {
        int promotion=sc.nextInt();
        if (promotion==1) {
            discount=(long) discount*0.98;
        }
    }
    System.out.println(Math.round(discount));
    
}
}
