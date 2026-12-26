public class ThreadExample1 {
    public static void main(String[] args) throws InterruptedException {
        MyRunnablethread r=new MyRunnablethread();
        Thread t1=new Thread(r);
        System.out.println("thread strating");

        //1.sleep()  //prints after 5 sec
        try{
            t1.sleep(5000);
        }catch(InterruptedException e){
            System.out.println("thread interrupted");
        }
        t1.start();
        t1.setName("New theread 1"); //setThread

        System.out.println(t1.getName()); //get thread name

       t1.join();
        //2. join()
        System.out.println(Thread.currentThread().getName());
        Thread t2=new Thread(()->{System.out.println("New thread 2");});
        t2.start();

        System.out.println("thread2 start and  end");



    }


}
class MyRunnablethread implements Runnable{
    @Override()
    public void run(){

        System.out.println("i am thread 1");
    }
}
