public class arraysum extends Thread {
    int[] arr;
    int start,end;
    int partialsum=0;
    arraysum(int[]arr,int start,int end){
this.arr=arr;
this.start=start;
this.end=end;
    }
    public void run(){
        for (int i = start; i < end; i++) {
            partialsum+=arr[i];
        }
    }
    public static void main(String[] args) {
        int[]arr={1,2,3,4,5,6,7,8,9,10};
        arraysum t1=new arraysum(arr, 0, arr.length/2);
        arraysum t2=new arraysum(arr, arr.length/2, arr.length);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
           e.printStackTrace();
        }
int totalsum=t1.partialsum+t2.partialsum;
System.out.println("total sum ="+totalsum);
    }
}
