import java.util.Scanner;

public class Palindrome_pyramid {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
                for(int k=1;k<=n;k++){
                    int l=n;
                    int s=2;
                    for(int k1=1;k1<=n;k1++){
                        if(k1<=n-k){
                            System.out.print(" ");
                        }
                        else{
                            System.out.print(l);
                        }
                        l--;
                    }
                    for(int k2=1;k2<=k-1;k2++){
                        System.out.print(s);
                        ++s;
                    }
                    System.out.println();
                }
            }
        }
  