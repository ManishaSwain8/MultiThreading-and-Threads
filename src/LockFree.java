import java.util.concurrent.atomic.AtomicInteger;

public class LockFree {
    public static void main(String[] args) throws InterruptedException {
        Counts counts=new Counts();
        Thread t1=new Thread(()->{
            for(int i=0;i<10000;i++){
                counts.Count();

            }
        });
        Thread t2=new Thread(()->{
            for(int i=0;i<10000;i++){
                counts.Count();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(counts.inceremet);

    }
}
//AutomicInteger
class Counts{
    //int inceremet=0;
    AtomicInteger inceremet=new AtomicInteger(0);
    public void Count(){
       inceremet.incrementAndGet();
    }

}