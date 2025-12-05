public class sychronize {
    int count=0;
    public synchronized void increment(){
count++;
System.out.println("count"+count);

    }
    public static void main(String[] args) {
        sychronize c= new sychronize();
        Thread t1=new Thread(()->{
c.increment();
        });
        Thread t2=new Thread(()->{
c.increment();
        });
        t1.start();
        t2.start();
    }
}
