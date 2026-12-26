public class VisibilityProblem {
    static boolean flag=false;
    public static void main(String args[]) {

        Thread t1=new Thread(()->{
            try{
                Thread.sleep(1000);

            } catch (InterruptedException e) {
               flag=true;
            }
        });

        Thread t2=new Thread(()->{
            while(!flag){
                System.out.print("Thread 2 running");
            }
            System.out.println("Thread 2 finished");
        });

        t2.start();
        t1.start();
    }
}
