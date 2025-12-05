public class zerostoend {
    static void zerostownd(int[] arr){
        int count=0;
        int n=arr.length;
        int[] temp=new int[n];
        for (int i = 0; i < n; i++) {
         if (arr[i]!=0) {
            temp[count++]=arr[i];
         }
            
           } 
        
        while (count<n) {
            temp[count++]=0;
        }
        for (int i = 0; i < n; i++) {
            arr[i]=temp[i];
        }
    }
    public static void main(String[] args) {
        int[] arr={1,2,0,4,0,5};
        zerostownd(arr);
        for(int i=0; i<arr.length; i++) {
           System.out.println("this is"+arr[i]);
        }
    }
}
