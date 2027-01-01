import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReaderwriterLock {
    public static void main(String[] args) throws InterruptedException {
        SharedResource sharedResource = new SharedResource();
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
class SharedResource {
    private int value=0;
    ReadWriteLock readerwriterLock=new ReentrantReadWriteLock();
    Lock readlock=readerwriterLock.readLock();
    Lock writelock=readerwriterLock.writeLock();

    //shared lock
    public int read(){
        readlock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + "read lock");
            return value;
        }
        finally{readlock.unlock();}

    }

    //exclusive lock
    public void write(int writtenvalue){
        writelock.lock();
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
            writelock.unlock();
        }
    }

}
