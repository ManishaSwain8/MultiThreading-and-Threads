public class MethodExample3 {
    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            System.out.println("thread 1 strating");
        });
        Thread thread1 = new Thread(() -> {
            System.out.println("thread 2 strating");
        });
        thread.start();
        thread1.start();
        System.out.println(thread1.getPriority());
        System.out.println(thread.getPriority());
        thread1.setPriority(10);
        System.out.println(thread1.getPriority());
    }
}