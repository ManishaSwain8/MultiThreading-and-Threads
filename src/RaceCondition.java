public class RaceCondition {
    public static void main(String[] args) throws InterruptedException {
        Count count1=new Count();
        Thread thread1=new Thread(()->{
            for(int i=0;i<=10000;i++){
            count1.increment();
        }});
        Thread thread2=new Thread(()->{
            for(int i=0;i<=10000;i++) {
                count1.increment();
            }
        });

        thread1.start();
        thread2.start();

        // main thread to wait till 2 threads are exceuted to replicate race condition
        thread1.join();
        thread2.join();

        System.out.println(count1.count);
    }
}
class Count{
    public int count=0;
    public void increment(){
        count++;
    }

}
//o/p- 12344,13000,1908 etc everytime diff valu