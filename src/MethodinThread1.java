public class MethodinThread1 {
    public static void main(String[] args) throws InterruptedException {
        Thread t3=new Thread();
        System.out.println( t3.isAlive());
        //isAlive()
        t3.start();
        System.out.println(t3.isAlive());
        t3.sleep(2000);
        System.out.println(t3.isAlive());
        //currentthread()
        System.out.println(Thread.currentThread().getName());
    }
}
