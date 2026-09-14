import java.util.Scanner;

public class Concentric_Rectangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<n*2;i++){
            for(int j=1;j<n*2;j++){
                if(j>=i || j<=(n*2)-i){
                    System.out.print(n);
                }
            }
            System.out.println();
        }
    }
}
