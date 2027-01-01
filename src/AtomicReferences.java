import java.util.concurrent.atomic.AtomicReference;

public class AtomicReferences {
    public static void main(String[] args) throws InterruptedException {
        BookSeat sb = new BookSeat();
        Thread t1 = new Thread(()->sb.bookSeat("manisha"));
        Thread t2 = new Thread(()->sb.bookSeat("kiran"));
        t2.start();
        Thread.sleep(1000);
        t1.start();
         System.out.println(sb.seat);

    }
}

class  BookSeat{
    AtomicReference<String> seat = new AtomicReference("EMPTY");

    boolean bookSeat(String name){
    String current=seat.get();
    if(current.equals("EMPTY")==false){
        return false;
    }
    return seat.compareAndSet("EMPTY",name);
    }
}