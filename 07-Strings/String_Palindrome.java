public class String_Palindrome {
    public static void main(String[] args) {
        String str=new String("raceca");
        System.out.print(palindrome(str));
    }
    public static boolean palindrome(String str){
        int left =0;
        int right=str.length()-1;
        while(left<=right){
            if(str.charAt(left)==str.charAt(right)){
                left++;
                right--;
            }
            else{
                return false;
        }
        }
        return true;
    }
}
