import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class excutor {
    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        Runnable task1=new Runnable() {
            public void run(){
                
                System.out.println("running");
            }

        };
        pool.execute(task1);
        pool.shutdown();
    }
}
