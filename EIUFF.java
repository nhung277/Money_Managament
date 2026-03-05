import java.util.Scanner;

public class EIUFF {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    double r= sc.nextDouble()/100;
    double f=sc.nextDouble()/100;
    double Y=sc.nextDouble();
    long N=sc.nextLong();
    double X=0;
    double step=1000000;

    while(step>=0.000001) {
        for(;;X+=step) {
            if(Calculate(X,Y,r,f,N)>=0) {
                            break;
                        }
                    }
                    X-=step;
                    step/=10;
                }
            System.out.printf("%.4f",X);
            }
            
            private static double Calculate(double X, double Y, double r, double f, long N) {
            for(int i=1;i<N;i++) {
               X+=X*r-Y;
               Y+=Y*f;
            }
            return X;
            }
}
