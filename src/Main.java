//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    MyThread myThread = new MyThread();
    myThread.start(); // without start tread will not be created. and defualt thread will be main only
    myThread.run(); //it retruns main 0\p-current thread is main (run()->logic not start thread)
    //can 2 threads cannot be started
    MyRunnable myRunnable = new MyRunnable();
    Thread thread = new Thread(myRunnable);
    thread.start();

    System.out.println(Thread.currentThread().getName());
    System.out.println(Thread.currentThread().getId()); //depricated
}
//Defining a thread, way to create thread .As we are extending thread indirecly we are implementing runnable as runnable is impleted by Thread class
class  MyThread extends Thread {

    @Override
    public void run(){
        System.out.println("MyThread");
        System.out.println(Thread.currentThread().getName());
    }

}
//Defining task
 class MyRunnable implements Runnable{
    @Override
    public void run(){
        System.out.println("MyRunnable");
        System.out.println(Thread.currentThread().getName());
    }
 }
