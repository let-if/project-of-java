import java.util.ArrayList;
import java.util.List;

public class prodcerconsumer {
    List<Integer>list=new ArrayList<>();
    int capacity=5;
    public synchronized void produce(int value){
        while (list.size()==capacity) {
             try {
            wait();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        list.add(value);
        System.out.println("list:"+value);
        notify();
        }
       
    }
     
    public synchronized void consume(){
        while (list.isEmpty()) {
             try {
            wait();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        int value=list.remove(0);
        System.out.println("list:"+value);
        notify();
        }
       
    }
    public static void main(String[] args) {
        prodcerconsumer shared=new prodcerconsumer();
        Thread producer=new Thread(()->{
            for (int i = 0; i < 10; i++) {
                shared.produce(i);
               try {
                Thread.sleep(500);
               } catch (InterruptedException e) {
                e.printStackTrace();
               }
            }
        });
        Thread consumer =new Thread(()->{
for (int i = 1; i < 10; i++) {
    shared.consume();
    try {
        Thread.sleep(500);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
}
        });
        producer.start();
        consumer.start();
    }

}
    


