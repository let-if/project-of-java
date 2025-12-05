public class twopointer{
    static int twosum(int[] arr,int ale){
        int n=arr.length;
        int count=0;
        for(int i=0; i<n ;i++){
        if(arr[i]!=ale) {
            arr[count]=arr[i];
            count++;
           
        }
        
        // int n=arr.length;
        // for (int i= 0; i < n; i++) {
        //     for (int j = i+1; j < n; j++) {
        //         if(arr[i]+arr[j]==target){
        //             return true;
        //         }
        //     }
        // }
        // int left=0;
        // int right=arr.length-1;
        // while (left<right) {
        //     int sum =arr[left]+arr[right];
        //     if (sum==target) {
        //         return true;
        //     }
        //     else if (sum<target) {
        //         left++;
        //     } else {
        //         right--;
        //     }
        // }
        // return false;
    }
    return count;
}
    public static void main(String[] args) {
        int []arr={3,3,5,6,7,7};//the aray must be sorted asending
//         int target=-2;
int ale=3;
//        if(twosum(arr, target)){
// System.out.println("true is here");
//        }
//         else{
//             System.out.println("false");
//         }
System.out.println(twosum(arr, ale));
    }
}


    
