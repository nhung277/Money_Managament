import java.util.Scanner;

public class FF {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double r= sc.nextDouble()/100;
    double f= sc.nextDouble()/100;
    double Y= sc.nextDouble();
    double N= sc.nextDouble();
    double X=0;
    double step =10000000;
    while(step>=0.000001) {
        for(;;X+=step) {
            if(Caculate(r, f, Y, N, X)>=0) {
                break;
            }
        }
        X-=step;
        step/=10;
    }
System.out.printf("%.4f",X);
}
    public static double Caculate(double r, double f,double Y,double N,double X ) {
        for( int i=1; i<N; i++) {
            X+=X*r-Y;
            Y+=Y*f;
        }
        return X;
    }

}
