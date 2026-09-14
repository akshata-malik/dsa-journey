import java.util.Scanner;

public class Binomial_coefficient {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter c and r values:");
        int n=sc.nextInt();
        int r=sc.nextInt();
        System.out.print("The Binomial coefficient is "+binomial_coeff_result(n,r));
    }
    public static int fac(int n){
        int res=1;
        for(int i=n;i>=1;i--){
            res*=i;
        }
        return res;
    }
    public static int binomial_coeff_result(int n,int r){
        int c_res=fac(n);
        int r_res=fac(r);
        int s_res=fac(n-r);
        int res=(c_res/((r_res)*(s_res)));
        return res;
    }
}
