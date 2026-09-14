import java.util.Scanner;

public class Inverted_HalfPyramid {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            int k=1;
            for(int j=n-i;j>0;j--){
                System.out.print(k);
                k++;
            }
            System.out.println();
        }
        System.out.println();
        method_2(n);
    }
    public static void method_2(int n) {
         for(int i=0;i<n;i++){
            int k=1;
            for(int j=1;j<=n-i;j++){
                System.out.print(j);
                k++;
            }
            System.out.println();
        }
        
    }
}
