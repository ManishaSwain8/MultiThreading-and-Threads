public class InterCommBtwThreads {
    public static void main(String[] args){

        //Thread communication not happening properly
        //if thread 1 runs first prints value and sets true
        //if thread 2 runs first it prints null and keeps false as thread is non deterministic
        Box box=new Box();
        Thread t1=new Thread(()->{
            for(int i=1;i<=20;i++){
                try{Thread.sleep(1000);
                    box.producer(i);
                }catch(InterruptedException e){}

            }
        });
        Thread t2=new Thread(()->{
            for(int i=1;i<=20;i++) {
                try {
                    Thread.sleep(70);
                    box.consumer();
                } catch (InterruptedException e) {
                }

            }
            });

        t2.start();
        t1.start();
    }
}
class Box{
    Integer item;
    boolean flag=false ;

    public synchronized void producer(int value) throws InterruptedException {
        while (flag==true){
             wait();
        }
        item=value;
        flag=true;
        System.out.println("Producer produces" +item);
        notify();

    }
    synchronized void  consumer() throws InterruptedException {
        while (flag==false){
            wait();
        }
        System.out.println("consumer consumes" +item);
        item= null;
        flag=false;
        notify();

    }
}