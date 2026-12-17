public class Search_element {
    public static void main(String[] args) {
        int a[]={4 ,5 ,6 ,7 ,0 ,1 ,2};
        int target=3;
        int low=0;int high=a.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if (a[mid] == target) {
                System.out.print(mid);
                return;
            }

            // Check if left half is sorted
            if (a[low] <= a[mid]) {

                // Check whether target belongs to left half
                if (target >= a[low] && target < a[mid]) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }

            }
            else{
                if(target>a[mid] && target>a[high]){
                    low=mid+1;
                }
                else{
                    high=mid-1;
                }
            }
        }
        System.out.print(-1);

    }
}
