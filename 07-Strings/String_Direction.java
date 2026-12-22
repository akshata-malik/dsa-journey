public class String_Direction { //O(n)
    public static void main(String[] args) {
        String path="WNNEENSWENN";
        System.out.print(direction(path));
    }
    public static float direction(String path){
        int x=0;
        int y=0;
        for(int i=0;i<path.length();i++){
            if(path.charAt(i)=='S'||path.charAt(i)=='s'){
                y--;
            }
            else if((path.charAt(i)=='n'||path.charAt(i)=='N')){
                y++;
            }
            else if((path.charAt(i)=='W'||path.charAt(i)=='w')){
                x--;
            }
            else{
                x++;
            }
        }
        int res=(x*x)+(y*y);
        float ans= (float) Math.sqrt(res);
        return ans;        
    }
    
}
