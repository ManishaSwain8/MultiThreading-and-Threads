public class SyncroniseEg {
    public static void main(String[] args) throws InterruptedException {
        Test test=new Test();
        Thread t1=new Thread(()-> {
            try {
                test.show();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2=new Thread(()-> {
            try {
                test.show();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
         t1.start();
         t2.start();
    }

}


class  Test {
    //void show()... give diff out put
        synchronized void show() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + "Show start");
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }
        System.out.println(Thread.currentThread().getName() + "Show finish");
    }
}
//o/p- Thread-0Show start
//Thread-0Show finish
//Thread-1Show start
//Thread-1Show finish

//else -Thread-0Show start
//Thread-1Show start
//Thread-0Show finish
//Thread-1Show finish
