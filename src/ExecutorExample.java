import java.util.concurrent.*;

public class ExecutorExample {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        //execute()--------
        /*ExecutorService executorService = Executors.newFixedThreadPool(5); //5 workers

        //5 tasks
        for(int i=0;i<5;i++){
            int taskId=i;
            executorService.execute(()->{
                System.out.println("Task"+taskId+"is performed by"+Thread.currentThread().getName());
            });
        }

        //task 5 but thread 2 , 2 wothh start work rest will wait in queue
    */

        //future()
        /*ExecutorService executorService = Executors.newFixedThreadPool(5);
        Future<Integer> f1= executorService.submit(()->10);
        System.out.println(f1.get());*/

        //Threadpoolexecutor
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                5,
                10,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(5));
        for(int i=0;i<5;i++){
        int taskId=1;
        executor.execute(()-> {
            System.out.println("Task" + taskId + "is performed by" + Thread.currentThread().getName());

        try{
            Thread.sleep(1000);
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        });
    }
}}
