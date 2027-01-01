import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinPools {
    public static void  main(String[] args) throws InterruptedException, ExecutionException {
        int arr[] ={1,2,3,4,5,6,7,8,9};

        ForkJoinPool pool = new ForkJoinPool();
        SumTask t1=new SumTask(arr,0,arr.length-1);
        int result=pool.invoke(t1);
        System.out.println(result);
        pool.shutdown();
    }

}
class SumTask extends RecursiveTask<Integer>{
    private int arrr[];
    private int start;
    private int end;

    public SumTask(int arr[] ,int start,int end)
    {
        this.arrr = arr;
        this.start = start;
        this.end = end;

    }
    @Override
    protected Integer compute() {
        //base condition-how to stop code

        if((end-start)==0){
            int sum=0;
            for (int i = start; i <= end; i++) {
                sum+=arrr[i];
            }
            return sum;
        }

        //main logic -->divide
        int mid=(start+end)/2;
        SumTask leftTask=new SumTask(arrr,start,mid);
        SumTask rightTask=new SumTask(arrr,mid+1,end);

        leftTask.fork();

        int sum2=rightTask.compute();
        int sum1=leftTask.join();
        //join
        return sum1+sum2;

    }
}