import java.util.Scanner;

public class purchase1 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double V= sc.nextDouble();
    int T= sc.nextInt();
    double N= sc.nextDouble();
    double M= sc.nextDouble();
    double step=0.0001;

    for(double r=0; r<1; r+=step) {
        double X=V-N;
        double F= X*Math.pow((1+r), T)-M*(Math.pow((1+r), T)-1)/((1+r)-1);

        if(F>0) {
           System.out.printf("%.3f",r);
            break;
        }
    }

}
}
