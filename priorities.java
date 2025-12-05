public class priorities extends Thread {

    public static void main(String[] args) {
        Thread high=new Thread(()->{
System.out.println("highest priority");
        });
        high.setPriority(MAX_PRIORITY);
        Thread mideum=new Thread(()->{
System.out.println("midum prioprity");
        });
        mideum.setPriority(NORM_PRIORITY);
        Thread low =new Thread(()->{
System.out.println("low prioprity");
        });
        low.setPriority(MIN_PRIORITY);
         low.start();
       
         mideum.start();
          high.start();
         
    }
}
