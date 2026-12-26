public class MethodinThread {
    public static void main(String[] args) throws InterruptedException {
        MyRunnablethread2 r=new MyRunnablethread2();
        Thread t1=new Thread(r);
        System.out.println("thread strating");

        try{
            t1.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("thread interrupted");
        }
        t1.start();
        System.out.println(Thread.currentThread().getName());

        //join()
        t1.join(1000);

        System.out.println(Thread.currentThread().getName());

        //interrup()
        Thread t2=new Thread(()->{while(Thread.currentThread().isInterrupted()){
            System.out.println("thread interrupted");
        }});
        t2.start();
        t2.sleep(2000);
        t2.interrupt();

        //isAlive()
        Thread t3=new Thread(r);
        try{
            t3.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("thread interrupted");
        }
        t3.start();
        //sleep()
        t3.sleep(2000);
        t3.isAlive();

    }

}
class MyRunnablethread2 implements Runnable{
    @Override()
    public void run(){

        System.out.println("i am thread 1");
    }
}

