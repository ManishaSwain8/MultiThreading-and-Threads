import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.StampedLock;

public class StampedLocks {
    public static void main(String[] args) throws InterruptedException {
        SharedResources sharedResource = new SharedResources();
        Thread t1= new Thread(()->sharedResource.read());
        Thread t2= new Thread(()->sharedResource.read());
        Thread t3= new Thread(()->sharedResource.read());

        Thread t4= new Thread(()->sharedResource.write(3));
        Thread t5= new Thread(()->sharedResource.write(0));
        Thread t6= new Thread(()->sharedResource.write(7));
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();

    }
}
class SharedResources {
    private int value=0;
    StampedLock lock = new StampedLock();


    //shared lock
    public int read(){
        long stamp=lock.tryOptimisticRead();
        int currentValue=value;
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){}
       if (lock.validate(stamp)==false){
           //fallover logic
           //try pesimistic logic
           stamp=lock.readLock();
           try{
               currentValue=value;
           }finally{
               lock.unlockRead(stamp);
           }
       }
       System.out.println(Thread.currentThread().getName()+"reading");
       return currentValue;
    }

    //exclusive lock
    public void write(int writtenvalue){
        long stamp=lock.writeLock();
        try {
            try{
                Thread.sleep(500);
                value=writtenvalue;
                System.out.println(Thread.currentThread().getName()+"write:"+writtenvalue);
            }
            catch (Exception e){
                Thread.currentThread().interrupt();
            }}
        finally{
           lock.unlockWrite(stamp);
        }
    }

    }

