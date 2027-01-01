import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLocks {
public static void main (String[] args) throws InterruptedException {
    Resource resource=new Resource();
    Thread t=new Thread(()->{resource.f1();});
    Thread t2=new Thread(()->{resource.f1();});
    Thread t3=new Thread(()->{resource.f1();});
    t.start();
    t2.start();
    //t3.sleep(7000);
    t3.start();
}
}
class Resource{
    Lock lock=new ReentrantLock();

    void f1(){
        lock.lock();
        try{
        System.out.println(Thread.currentThread().getName() + "entered");
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + "exited");
        }}
        finally
        {
            lock.unlock();
        }
    }

}
