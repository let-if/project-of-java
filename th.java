public class th{
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            try {
                
                    System.out.println("Hello");
                    Thread.sleep(1000); // 1 second
                
            } catch (InterruptedException e) {
                // Thread interrupted, exit
            }
        });
         Thread t2 = new Thread(() -> {
            try {
                
                    System.out.println("world");
                    Thread.sleep(1500); // 1 second
                
            } catch (InterruptedException e) {
                // Thread interrupted, exit
            }
        });
        Thread t3=new Thread(()->{
try {
    System.out.println("java");
    Thread.sleep(2000);
} catch (InterruptedException e) {
    // TODO: handle exception
}
        });
        t1.start();
        t2.start();
        t3.start();
    }
}