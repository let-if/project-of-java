import java.util.HashSet;

public class removeduplicate {
    static void remove(int[] arr){
        int n=arr.length;
        HashSet<Integer> s=new HashSet<>();
        int idx=0;
        for (int i = 0; i < n; i++) {
            if (!s.contains(arr[i])) {
                s.add(arr[i]);
                arr[idx++]=arr[i];
            }
            
        }
        
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,4,4};
       remove(arr);
        for (int i : arr) {
            System.out.println("this is"+arr[i]);
        }
    }
}
